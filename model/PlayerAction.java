package com.gamecraft.model;

public class PlayerAction {
    public enum ActionStatus {
        PENDING,
        IN_PROGRESS,
        COMPLETED,
        CANCELLED
    }
    private int actionId;
    private String playerName;
    private CraftingRecipe recipe;
    private ActionStatus status;

    public PlayerAction(int actionId, String playerName, CraftingRecipe recipe){
        this.actionId = actionId;
        this.playerName = playerName;
        this.recipe = recipe;
        this.status = ActionStatus.PENDING;
    }

    public int actionId(){
        return this.actionId;
    }
    public String player(){
        return this.playerName;
    }
    public CraftingRecipe recipe(){
        return this.recipe;
    }

    public ActionStatus status(){
        return status;
    }
    public void updateStatus(ActionStatus status){
        this.status = status;
    }
    @Override
    public String toString() {
        return actionId + ":" + playerName + ":" + recipe.name() + ":" + status;
    }
}
