package com.example.sample.dao;

import java.util.List;

import com.example.sample.model.Item2;

public interface ItemDao2 {

    List<Item2> findAll();

    Item2 save(Item2 item);
}
