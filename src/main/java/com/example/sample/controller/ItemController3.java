package com.example.sample.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.sample.model.Item3;
import com.example.sample.service.ItemService3;

@RestController
@RequestMapping("/items3")
public class ItemController3 {

    private final ItemService3 itemService;

    public ItemController3(ItemService3 itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public List<Item3> getAll() {
        return itemService.getAll();
    }

    @PostMapping
    public Item3 create(@RequestBody Item3 item) {
        return itemService.create(item);
    }
}
