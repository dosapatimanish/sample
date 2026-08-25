package com.example.sample.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.sample.model.Item2;
import com.example.sample.service.ItemService2;

@RestController
@RequestMapping("/items2")
public class ItemController2 {

    private final ItemService2 itemService;

    public ItemController2(ItemService2 itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public List<Item2> getAll() {
        return itemService.getAll();
    }

    @PostMapping
    public Item2 create(@RequestBody Item2 item) {
        return itemService.create(item);
    }
}
