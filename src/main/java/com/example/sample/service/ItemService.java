package com.example.sample.service;

import java.util.List;

import com.example.sample.model.Item;

public interface ItemService {

    List<Item> getAll();

    Item create(Item item);
}
