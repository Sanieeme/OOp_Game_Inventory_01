package com.gamecraft.service;

import com.gamecraft.model.CraftingRecipe;
import com.gamecraft.model.PlayerAction;

import java.util.*;

public abstract class CraftingStation {
    private String stationName;
    private Map<String, CraftingRecipe> recipes;
    private List<PlayerAction> actionQueue;
    private int actionCounter;

    public CraftingStation(String stationName){
        this.stationName = stationName;
        this.recipes = new HashMap<>();
        this.actionQueue = new ArrayList<>();
        this.actionCounter = 0;
    }

    public void addRecipe(CraftingRecipe recipe){
        recipes.put(recipe.name(), recipe);
    }
    public CraftingRecipe getRecipe(String name){
        return recipes.get(name);
    }
    public Map<String, CraftingRecipe> getAllRecipes(){
        return Collections.unmodifiableMap(recipes);
    }
    public PlayerAction startAction(String playerName, String recipeName) {
        CraftingRecipe recipe = getRecipe(recipeName);
        if (recipe == null){
            throw new IllegalArgumentException("Recipe not found");
        }
        PlayerAction action = new PlayerAction(++actionCounter, playerName, recipe);
        actionQueue.add(action);
        return action;
    }
    public PlayerAction processNextAction(){
        for (PlayerAction action : actionQueue){
            if (action.status() == PlayerAction.ActionStatus.PENDING){
                action.updateStatus(PlayerAction.ActionStatus.IN_PROGRESS);
                craft(action);
                action.updateStatus(PlayerAction.ActionStatus.COMPLETED);
            }
            return action;
        }
        return null;
    }

    public List<PlayerAction> actionQueue(){
        return new ArrayList<>(actionQueue);
    }

    public String stationName(){
        return this.stationName;
    }
    protected abstract void craft(PlayerAction action);


}
