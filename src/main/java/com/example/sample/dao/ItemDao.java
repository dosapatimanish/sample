package com.example.sample.dao;

import java.util.List;

import com.example.sample.model.Item;

public interface ItemDao {

    List<Item> findAll();

    Item findById(Long id);

    Item save(Item item);
}
