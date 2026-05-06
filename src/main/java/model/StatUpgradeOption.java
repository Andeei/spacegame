package model;

public class StatUpgradeOption {

    public String name;
    public int weight;
    public Runnable applyEffect;

    public StatUpgradeOption(String name, int weight, Runnable applyEffect) {
        this.name = name;
        this.weight = weight;
        this.applyEffect = applyEffect;
    }

    public void apply() {
        applyEffect.run();
    }

}
