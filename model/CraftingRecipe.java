package com.gamecraft.model;
import  com.gamecraft.model.Item;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static java.lang.reflect.Array.get;

public class CraftingRecipe {
    private String name;
    private List<Item> requiredItems;

    public CraftingRecipe(String name, List<Item> requiredItems) {
        this.name = name;
        this.requiredItems = new ArrayList<>(requiredItems);
    }
    public void addItem( Item items){
        requiredItems.add(items);
    }

    public String name(){
        return this.name;
    }
    public List<Item> requiredItems(){
        return new ArrayList<>(requiredItems);
    }

    @Override
    public String toString() {
        return name + " " + requiredItems ;
    }

}
