package com.example.sample.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.example.sample.model.Item5;

public interface ItemRepository5 extends JpaRepository<Item5, Long> {

    // Native SQL - real table/column names, runs straight against item5.
    @Query(value = "SELECT * FROM item5", nativeQuery = true)
    List<Item5> findAllNative();

    // Native INSERT via @Modifying doesn't populate the entity's
    // generated id (unlike save()/getGeneratedKeys()), so the service
    // re-reads the row by name afterward to get the id back.
    @Modifying
    @Transactional
    @Query(value = "INSERT INTO item5 (name) VALUES (:name)", nativeQuery = true)
    void insertNative(@Param("name") String name);

    @Query(value = "SELECT * FROM item5 WHERE name = :name ORDER BY id DESC FETCH FIRST 1 ROWS ONLY",
            nativeQuery = true)
    Item5 findTopByNameNative(@Param("name") String name);
}
