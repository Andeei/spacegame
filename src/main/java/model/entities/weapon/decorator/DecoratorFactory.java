package model.entities.weapon.decorator;

import model.items.Weapon;

public interface DecoratorFactory {

    public WeaponDecorator createDecorator(Weapon wrapped);
}
