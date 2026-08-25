package com.example.sample.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.sample.dao.ItemRepository3;
import com.example.sample.model.Item3;

@Service
public class ItemServiceImpl3 implements ItemService3 {

    private final ItemRepository3 itemRepository;

    public ItemServiceImpl3(ItemRepository3 itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public List<Item3> getAll() {
        return itemRepository.findAll();
    }

    @Override
    public Item3 create(Item3 item) {
        return itemRepository.save(item);
    }
}
