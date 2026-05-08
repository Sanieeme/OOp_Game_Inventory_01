package com.gamecraft.model;

public class Item {
    private String name;
    private int quantity;

    public Item(String name, int quantity){
        this.name = name;
        this.quantity = quantity;
    }

    public String name(){
        return this.name;
    }
    public int quantity() {
        return this.quantity;
    }
    public void updateQuantity(int quantity){
        if (quantity < 0){
            throw new IllegalArgumentException("quantity can not be negative");
        }
        this.quantity = quantity;
    }


    @Override
    public String toString(){
        return name + ": " + quantity;
    }
}
