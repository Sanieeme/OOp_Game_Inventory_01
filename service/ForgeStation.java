package com.gamecraft.service;

import com.gamecraft.model.PlayerAction;

public class ForgeStation extends CraftingStation{
    public ForgeStation(String forgeStation){
        super(forgeStation);
    }
    @Override
    protected void craft(PlayerAction action){
        System.out.println(stationName() +
                "forging" + action.recipe().name() +
                "for" + action.player() +
                "using heat and metal shaping.");
    }
}
