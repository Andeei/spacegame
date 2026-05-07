package model.entities.weapon.decorator;

import model.RoomTheme;
import model.items.Weapon;

public class ElementalFactory implements DecoratorFactory {

    private RoomTheme theme;

    public ElementalFactory(RoomTheme theme){
        this.theme = theme;
    }

    @Override
    public WeaponDecorator createDecorator(Weapon wrapped) {
        return switch (theme){
            case OUTSKIRTS -> new CombustibleDecorator(wrapped);
            case COLONY -> new CryoDecorator(wrapped);
            case MILITARY -> new SuperChargedDecorator(wrapped);
        };
    }
}
