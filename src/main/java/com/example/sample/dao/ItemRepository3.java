package com.example.sample.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.sample.model.Item3;

// Plain ORM - no custom queries, Hibernate handles everything via
// entity mapping (findAll()/save() come straight from JpaRepository).
public interface ItemRepository3 extends JpaRepository<Item3, Long> {
}
