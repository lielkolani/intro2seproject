package edu.starter;

public class Standard extends Combatant{

    public Standard(int startingHP, int maxHP) {
        super(startingHP, maxHP);
    }

    @Override
    protected int baseAttack() {
        return 10;
    }

    @Override
    protected int defenseBlock() {
        return 5;
    }

    public String name() {
        return "Standard";
    }
}
