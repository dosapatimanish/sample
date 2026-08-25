package com.example.sample.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.sample.dao.ItemDao;
import com.example.sample.model.Item;

@Service
public class ItemServiceImpl implements ItemService {

    private final ItemDao itemDao;

    public ItemServiceImpl(ItemDao itemDao) {
        this.itemDao = itemDao;
    }

    @Override
    public List<Item> getAll() {
        return itemDao.findAll();
    }

    @Override
    public Item create(Item item) {
        return itemDao.save(item);
    }
}
