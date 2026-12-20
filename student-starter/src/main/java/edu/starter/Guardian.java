package edu.starter;

final class Guardian extends Combatant{

    public Guardian() {
        super(130, 130);
    }

    @Override
    protected int baseAttack() {
        return 8;
    }

    @Override
    protected int defenseBlock() {
        return 7;
    }

    public String name() {
        return "Guardian";
    }

}
