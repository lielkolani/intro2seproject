package edu.starter;
import java.util.Scanner;

public class Battle {

    public static boolean isDefeated(Combatant combatant) {
        return combatant.getHealth() <= 0;
    }

    public static boolean playBattle(Combatant player, Combatant enemy, EventJournal<AdventureEvent> journal, int encounterNumber) {
        Scanner scan = new Scanner(System.in);
        player.clearDefense();
        while (!isDefeated(player) && !isDefeated(enemy)) {
            System.out.println("Player's Health: " + player.getHealth() + ", Resources: " + player.getResources() + ", Pending Defense: " + player.getDefense());
            System.out.println("Enemy's Health: " + enemy.getHealth());
            System.out.println("Choose an action: (ATK, DEF, RES, SPC)");
            String action = scan.nextLine().trim().toUpperCase();
            boolean validAction = true;
            int prevHealth = enemy.getHealth();
            switch (action) {
                case "ATK" -> {
                    player.attack(enemy);
                    DamageEvent damage = new DamageEvent(encounterNumber, player.name(), "Enemy", "Attack", player.attackDamage(), prevHealth - enemy.getHealth());
                    journal.append(damage);
                }
                case "DEF" -> player.defend();
                case "RES" -> {
                    if (!player.recoverResources()) {
                        System.out.println("Max resources!");
                        validAction = false;
                    }
                }
                case "SPC" -> {
                    if (!player.specialAttack(enemy)) {
                        System.out.println("Not enough resources!");
                        validAction = false;
                    } else {
                        DamageEvent damage = new DamageEvent(encounterNumber, player.name(), "Enemy", "Special", 15, prevHealth - enemy.getHealth());
                        journal.append(damage);
                    }
                }
                case "INFO" -> {
                    System.out.println("--- Actions ---");
                    System.out.println("ATK - Deals Damage Based on your profile.");
                    validAction = false;
                }
                default -> {
                    System.out.println("Not a valid action!");
                    validAction = false;
                }
            }

            if (validAction && enemy.getHealth() > 0) {
                int playerPrevHealth = player.getHealth();
                enemy.attack(player);
                DamageEvent enemyAttack = new DamageEvent(encounterNumber, "Enemy", player.name(), "Counter Attack", enemy.attackDamage(), playerPrevHealth - player.getHealth());
                journal.append(enemyAttack);
            }
        }
        return (isDefeated(enemy));
        
    }
}
