package model.entities;

import model.RoomTheme;

public class EntityUtility {

    public static EntityFactory createFactory(RoomTheme theme) {
        return switch (theme){
            case OUTSKIRTS -> new OutskirtsEntityFactory();
            case  COLONY -> new ColonyEntityFactory();
            case MILITARY -> new MilitaryEntityFactory();
        };
    }
}
