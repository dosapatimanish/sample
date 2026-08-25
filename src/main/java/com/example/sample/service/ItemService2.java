package com.example.sample.service;

import java.util.List;

import com.example.sample.model.Item2;

public interface ItemService2 {

    List<Item2> getAll();

    Item2 create(Item2 item);
}
