package com.example.sample.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.example.sample.model.Item2;

@Repository
public class ItemDaoImpl2 implements ItemDao2 {

    private static final RowMapper<Item2> ROW_MAPPER = (ResultSet rs, int rowNum) ->
            new Item2(rs.getLong("id"), rs.getString("name"));

    private final JdbcTemplate jdbcTemplate;

    public ItemDaoImpl2(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Item2> findAll() {
        return jdbcTemplate.query("SELECT id, name FROM item2", ROW_MAPPER);
    }

    @Override
    public Item2 save(Item2 item) {
        String sql = "INSERT INTO item2 (name) VALUES (?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, item.getName());
            return ps;
        }, keyHolder);

        Number key = keyHolder.getKey();
        item.setId(key != null ? key.longValue() : null);
        return item;
    }
}
