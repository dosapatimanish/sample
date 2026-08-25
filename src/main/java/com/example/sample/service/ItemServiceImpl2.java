package com.example.sample.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.sample.dao.ItemDao2;
import com.example.sample.model.Item2;

@Service
public class ItemServiceImpl2 implements ItemService2 {

    private final ItemDao2 itemDao;

    public ItemServiceImpl2(ItemDao2 itemDao) {
        this.itemDao = itemDao;
    }

    @Override
    public List<Item2> getAll() {
        return itemDao.findAll();
    }

    @Override
    public Item2 create(Item2 item) {
        return itemDao.save(item);
    }
}
