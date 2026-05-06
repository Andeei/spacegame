package model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

import model.items.Item;

public class TerminalRecipe implements Serializable {
    @JsonProperty("item")
    private Item item;

    @JsonProperty("cost")
    private int cost;

    public TerminalRecipe() {
    }

    public Item getItem() {
        return item;
    }

    public int getCost() {
        return cost;
    }

}
