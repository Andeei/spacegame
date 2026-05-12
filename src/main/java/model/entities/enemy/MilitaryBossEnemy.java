package model.entities.enemy;

import model.items.Item;
import model.items.Key;

import java.util.List;

public class MilitaryBossEnemy extends Enemy {

    public MilitaryBossEnemy() {
        this.setName("Arc-Hornet");
        this.setDescription("An Arc-Hornet! A serious security drone. Seems to be in a state of panic.");
        this.setHealth(80);
        this.setAttack(10);
        this.setDefense(6);
        this.setDropCount(4);
        this.setAttackSpeed(1200);
        this.setSoundFile("laser2.wav");

        Key redKeyCard = new Key();
        redKeyCard.setName("red-key-card");
        redKeyCard.setDescription("A security 'red-key-card' used to access the colony interior.");
        redKeyCard.setHeldDescription("A cracked but functional keycard with faded military markings. A child's photo is on the back.");
        redKeyCard.setWeight(0.1f);
        redKeyCard.setKeyId("red-key-card");

        this.setIDrops(List.of(redKeyCard));
    }
}