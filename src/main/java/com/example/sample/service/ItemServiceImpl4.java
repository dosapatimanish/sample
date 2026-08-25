package com.example.sample.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.sample.dao.ItemRepository4;
import com.example.sample.model.Item4;

@Service
public class ItemServiceImpl4 implements ItemService4 {

    private final ItemRepository4 itemRepository;

    public ItemServiceImpl4(ItemRepository4 itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public List<Item4> getAll() {
        return itemRepository.findAllJpql();
    }

    @Override
    public Item4 create(Item4 item) {
        // JPQL can't INSERT - persisting still goes through save().
        return itemRepository.save(item);
    }
}
