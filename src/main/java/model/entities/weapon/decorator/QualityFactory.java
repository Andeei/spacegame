package model.entities.weapon.decorator;

import model.RoomTheme;
import model.items.Weapon;

public class QualityFactory implements DecoratorFactory{

    private RoomTheme theme;

    public QualityFactory(RoomTheme theme){
        this.theme = theme;
    }

    @Override
    public WeaponDecorator createDecorator(Weapon wrapped) {
        return switch (theme){
            case OUTSKIRTS -> new RuinedDecorator(wrapped);
            case COLONY -> new WornDecorator(wrapped);
            case MILITARY -> new MilitaryDecorator(wrapped);
        };
    }
}

