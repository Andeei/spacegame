package model.entities.weapon.decorator;

import model.RoomTheme;

public class DecoratorUtility {

    public static DecoratorFactory createFactory(String decorator, RoomTheme theme) {
        return switch (decorator) {
            case "Elemental" -> new ElementalFactory(theme);
            case "Quality" -> new QualityFactory(theme);
            default -> throw new IllegalStateException("Unexpected value: " + decorator);
        };
    }
}
