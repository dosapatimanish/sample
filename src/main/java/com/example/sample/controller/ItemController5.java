package com.example.sample.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.sample.model.Item5;
import com.example.sample.service.ItemService5;

@RestController
@RequestMapping("/items5")
public class ItemController5 {

    private final ItemService5 itemService;

    public ItemController5(ItemService5 itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public List<Item5> getAll() {
        return itemService.getAll();
    }

    @PostMapping
    public Item5 create(@RequestBody Item5 item) {
        return itemService.create(item);
    }
}
