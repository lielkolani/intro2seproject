package edu.starter;

public class Striker extends Combatant{

    public Striker() {
        super(80, 80);
    }

    @Override
    protected int baseAttack() {
        return 12;
    }

    @Override
    protected int defenseBlock() {
        return 5;
    }

    public String name() {
        return "Striker";
    }
}
