package com.example.sample.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.sample.model.Item4;
import com.example.sample.service.ItemService4;

@RestController
@RequestMapping("/items4")
public class ItemController4 {

    private final ItemService4 itemService;

    public ItemController4(ItemService4 itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public List<Item4> getAll() {
        return itemService.getAll();
    }

    @PostMapping
    public Item4 create(@RequestBody Item4 item) {
        return itemService.create(item);
    }
}
