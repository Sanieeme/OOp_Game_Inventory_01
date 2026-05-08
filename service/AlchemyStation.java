package com.gamecraft.service;

import com.gamecraft.model.PlayerAction;

public class AlchemyStation extends CraftingStation{
    public AlchemyStation(String alchemystation){
        super(alchemystation);
    }
    @Override
    protected void craft(PlayerAction action){
        System.out.println( stationName() +
                "brewing" + action.recipe().name() +
                "for" + action.player() +
                "using magical alchemy processes.");
    }
}
