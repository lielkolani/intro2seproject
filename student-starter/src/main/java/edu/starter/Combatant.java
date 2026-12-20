package edu.starter;

public abstract class Combatant {
    private int health;
    private int maxHealth;
    private int resources;
    private int attackUpgrade;
    private int pendingDefense;
    private int healthRecovery;

     // @inv: 0<=HP<=maximumHealth; 0<=resources<=10; Attack never decreases.
    protected Combatant(int health, int maxHealth) {
        this.health = health;
        this.maxHealth = maxHealth;
        this.resources = 5;
        this.attackUpgrade = 0;
        this.pendingDefense = 0;
        this.healthRecovery = 25;

    }

    public abstract String name();
    protected abstract int baseAttack();
    protected abstract int defenseBlock();

    // @inv: takeDamage always leaves the player on >=0 HP.
    public final void takeDamage(int damage) {
        if ((health - (damage - pendingDefense)) < 0) {
            health = 0;
        } else {
            health -= (damage - pendingDefense);
        }
        pendingDefense = 0;
    }

    public final int attackDamage() {
        return baseAttack() + attackUpgrade;
    }

    public final void defend() {
        this.pendingDefense = defenseBlock();
    }
    
    public int getHealth() {
        return health;
    }

    public int getResources() {
        return resources;
    }

    public int getDefense() {
        return pendingDefense;
    }

    public int getBaseDamage() {
        return baseAttack();
    }
    
    public void clearDefense() {
        pendingDefense = 0;
    }

    public void attack(Combatant enemy) {
        enemy.takeDamage(attackDamage());
    }

    // @inv: always does 15 damage.
    public boolean specialAttack(Combatant enemy) {
        if (resources >= 3) {
            resources -= 3;
            enemy.takeDamage(15);
            return true;
        } else {
            return false;
        }
    }

    // @inv: always leaves player on <=10 resources. doesn't affect
    public boolean recoverResources() {
        if (resources <= 7) {
            resources += 3;
            return true;
        } else if (7 < resources && resources < 10) {
            resources = 10;
            return true;
        } else {
            return false;
        }
    }

    // @post: RECOVERY makes HP = min(maxHP, oldHP + 25), withouth changing resources or Attack.
    public void recover() {
        // HP cap enforcement.
        if (health <= maxHealth - healthRecovery) {
            health += healthRecovery;
        } else {
            health = maxHealth;
        }
    }

    // @post: POWER makes Attack = oldAttack + 2, without changing HP or resources.
    public final void power() {
        attackUpgrade += 2;
    }
}
