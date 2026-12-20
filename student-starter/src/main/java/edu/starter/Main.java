package edu.starter;
import java.util.Scanner;
/** Student-owned game entry point; replace this message with your own implementation. */
public final class Main {
    public static void main(String [] args) {
        Scanner scan = new Scanner(System.in);
        Combatant player = null;
        EventJournal<AdventureEvent> journal = new EventJournal<>(); 
        while (player == null) {
            System.out.println("Choose your profile:");
            System.out.println("PROFILE   |  Max HP  |  Basic Attack  |  Defend Blocks");
            System.out.println("------------------------------------------------------");
            System.out.println("STANDARD  |   100    |      10        |        5      ");
            System.out.println("GUARDIAN  |   130    |       8        |        7      ");
            System.out.println("STRIKER   |    80    |      12        |        5      ");
            String choice = scan.nextLine().trim().toUpperCase();
            switch(choice) {
                case "GUARDIAN" -> player = new Guardian();
                case "STRIKER" -> player = new Striker();
                case "STANDARD" -> player = new Standard(100, 100);
                default -> System.out.println("Not a profile. Try Again.");
            }
        }
        Combatant enemy1 = new Standard(30, 30);
        boolean firstWin = Battle.playBattle(player, enemy1, journal, 1);
        boolean rewardChosen = false; // guarantees a single reward choice.

        // @pre: A reward can be selected only after a vectory in Encounter 1.
        if (!firstWin) {
            System.out.println("Player Defeated! Game Over.");
        } else {
            System.out.println("You've defeated the 1st enemy! Choose a reward (POW, REC)");
            // safety: invalid input and repeated reward attempts leave all state unchanged.
            while (!rewardChosen) {
                Reward chosenReward = Reward.chooseReward();
                int prevHealth = player.getHealth();
                int prevAttack = player.attackDamage();
                int delta = 0;
                if (chosenReward != null) {
                    switch(chosenReward) {
                        case REC ->  { 
                            System.out.println("Applied Recovery.");
                            player.recover(); 
                            delta = player.getHealth() - prevHealth;
                        }
                        case POW ->  {
                            System.out.println("Applied Power."); 
                            player.power(); 
                            delta = player.attackDamage() - prevAttack;
                        }
                    }
                    rewardChosen = true;
                    RewardEvent reward = new RewardEvent(1, player.name(), chosenReward, delta);
                    journal.append(reward);
                } else {
                    System.out.println("Invalid input. Try again.");
                }
            }

            Combatant enemy2 = new Standard(45, 45); // new enemy, same resources and max damage.
            boolean secondWin = Battle.playBattle(player, enemy2, journal, 2);
            
            if (secondWin) {
                System.out.println("You won the adventure!");
            } else {
                System.out.println("Player Defeated! Game over.");
            }
        }
        for (AdventureEvent event : journal) {
            System.out.println(event.description());
        }
        scan.close();
    }
}
