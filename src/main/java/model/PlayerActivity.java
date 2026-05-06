package model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PlayerActivity {

    @JsonProperty("kills")
    public int kills;
    @JsonProperty("currencySpent")
    public int currencySpent;
}
