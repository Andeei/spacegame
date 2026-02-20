package model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Item {
    @JsonProperty( "itemName" )
    private String itemName;

    @JsonProperty( "itemWeight" )
    private String itemWeight;

    @JsonProperty( "itemDescription" )
    private String itemDescription;

    public Item() {
        this.itemName = itemName;
        this.itemWeight = itemWeight;
        this.itemDescription = itemDescription;
    }


    public String getItemName() {
        return itemName;
    }

    public void setItemName( String name ) {
        this.itemName = name;
    }

    public String getItemWeight() {
        return itemWeight;
    }

    public void setItemWeight( String weight ) {
        this.itemWeight = weight;
    }

    public String getItemDescription() {
        return itemDescription;
    }

    public void setItemDescription( String itemDescription ) {
        this.itemDescription = itemDescription;
    }

    @Override
    public String toString() {

        return "\n" + "-".repeat( 50 ) +
                "\nITEM: " + itemName +
                "\n\nitemName=" + itemName +
                "\nitemWeight=" + itemWeight +
                "\nitemDescription=" + itemDescription;

    }


}
