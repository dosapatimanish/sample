package com.example.sample.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.sample.dao.ItemRepository5;
import com.example.sample.model.Item5;

@Service
public class ItemServiceImpl5 implements ItemService5 {

    private final ItemRepository5 itemRepository;

    public ItemServiceImpl5(ItemRepository5 itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public List<Item5> getAll() {
        return itemRepository.findAllNative();
    }

    @Override
    public Item5 create(Item5 item) {
        itemRepository.insertNative(item.getName());
        // Native INSERT doesn't hand back a generated id, so re-fetch.
        return itemRepository.findTopByNameNative(item.getName());
    }
}
