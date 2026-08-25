package com.example.sample.model;

public class Item2 {

    private Long id;

    private String name;

    public Item2() {
    }

    public Item2(String name) {
        this.name = name;
    }

    public Item2(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
