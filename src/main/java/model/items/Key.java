package model.items;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;


@JsonTypeName( "key" )
public class Key extends Item {

    @JsonProperty( "keyId" )
    private String keyId;

    public Key() {
        this.keyId = keyId;
    }

}
