package model;


import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

public class Exit implements Serializable {

    // since we are mapping the direction to the exit, we don't need
    // the direction here

    // target=where the exit goes
    @JsonProperty( "target" )
    private String target;

    @JsonProperty( "locked" )
    // since most doors will probably not be locked hopefully this defaults
    // them to being unlocked
    private boolean locked = false;

    // which key opens the door
    @JsonProperty( "exitKeyId" )
    private String exitKeyId = "";


    public Exit() {
        this.target = target;
        this.locked = locked;
        this.exitKeyId = exitKeyId;
    }


    public String getExitKeyId() {
        return exitKeyId;
    }

    public void setExitKeyId( String exitKeyId ) {
        this.exitKeyId = exitKeyId;
    }

    public boolean isLocked() {
        return locked;
    }

    public void setLocked( boolean locked ) {
        this.locked = locked;
    }

    public String getTarget() {
        return target;
    }

    public void setTarget( String target ) {
        this.target = target;
    }


    @Override
    public String toString() {

        return "\n" + "-".repeat( 50 ) +
                "\nEXIT INFO:" +
                "\n\ntarget=" + target +
                "\nlocked=" + locked +
                "\nexitKeyId=" + exitKeyId + "\n";


    }


}
