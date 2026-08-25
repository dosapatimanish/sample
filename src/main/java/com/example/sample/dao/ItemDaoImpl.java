package com.example.sample.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.stereotype.Repository;

import com.example.sample.model.Item;

@Repository
public class ItemDaoImpl implements ItemDao {

    private final DataSource dataSource;

    public ItemDaoImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public List<Item> findAll() {
        String sql = "SELECT id, name FROM item";

        Connection connection = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            connection = dataSource.getConnection();
            ps = connection.prepareStatement(sql);
            rs = ps.executeQuery();

            List<Item> items = new ArrayList<>();
            while (rs.next()) {
                items.add(new Item(rs.getLong("id"), rs.getString("name")));
            }
            return items;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find all items", e);
        } finally {
            close(rs, ps, connection);
        }
    }

    @Override
    public Item findById(Long id) {
        String sql = "SELECT id, name FROM item WHERE id = ?";

        Connection connection = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            connection = dataSource.getConnection();
            ps = connection.prepareStatement(sql);
            ps.setLong(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                return new Item(rs.getLong("id"), rs.getString("name"));
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find item with id " + id, e);
        } finally {
            close(rs, ps, connection);
        }
    }

    @Override
    public Item save(Item item) {
        String sql = "INSERT INTO item (name) VALUES (?)";

        Connection connection = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            connection = dataSource.getConnection();
            ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, item.getName());
            ps.executeUpdate();

            rs = ps.getGeneratedKeys();
            if (rs.next()) {
                item.setId(rs.getLong(1));
            }
            return item;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to save item", e);
        } finally {
            close(rs, ps, connection);
        }
    }

    private void close(ResultSet rs, Statement ps, Connection connection) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                // ignore
            }
        }
        if (ps != null) {
            try {
                ps.close();
            } catch (SQLException e) {
                // ignore
            }
        }
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                // ignore
            }
        }
    }
}
