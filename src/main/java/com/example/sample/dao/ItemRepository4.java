package com.example.sample.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.sample.model.Item4;

public interface ItemRepository4 extends JpaRepository<Item4, Long> {

    // JPQL - queries the entity/field names (Item4.name), not the
    // table/column names. Hibernate translates this to SQL underneath.
    @Query("SELECT i FROM Item4 i")
    List<Item4> findAllJpql();

    // JPQL has no INSERT statement, so creation still goes through
    // the standard JpaRepository.save() (see ItemServiceImpl4).
}
