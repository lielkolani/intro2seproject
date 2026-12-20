package edu.starter;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Iterator;

import org.junit.jupiter.api.Test;
public class StarterTest {
    @Test void clampingIsCorrect(){assertEquals(10,Checks.within(12,0,10));}
    @Test void missingNumberIsRejected(){assertEquals(-1,ConsoleChoice.read(new java.util.Scanner("abc\n"),1,4));}
    // Unit tests T01-T14.
    @Test void standardCombatant() { // Requirements for standard profile.
        // Arrange
        Combatant unit = new Standard(100, 100);
        // Act
        assertEquals(10, unit.attackDamage());
        assertEquals(0, unit.getDefense());
        unit.defend();
        assertEquals(5, unit.getDefense());
    }
    @Test void guardianCombatant() { // Requirements for guardian profile.
        Combatant unit = new Guardian();
        assertEquals(130, unit.getHealth());
        assertEquals(8, unit.attackDamage());
        assertEquals(0, unit.getDefense());
        unit.defend();
        assertEquals(7, unit.getDefense());
    }
    @Test void strikerCombatant() { // Requirements for striker profile.
        Combatant unit = new Striker();
        assertEquals(80, unit.getHealth());
        assertEquals(12, unit.attackDamage());
        assertEquals(0, unit.getDefense());
        unit.defend();
        assertEquals(5, unit.getDefense());
    }
    @Test void guardianDefenseBlocksSeven() { // guardian's defense is 7, compared to striker or standard's 5.
        // Arrange
        Combatant unit = new Guardian();
        // Act
        unit.defend();
        unit.takeDamage(10);
        // Assert: 130 - (10 - 7) = 127
        assertEquals(127, unit.getHealth());
    }
    @Test void strikerDefenseBlocksFive() { // same as the last one but for striker/standard (same)
        Combatant unit = new Striker();
        unit.defend();
        unit.takeDamage(10);
        assertEquals(75, unit.getHealth());
    }
    @Test void HPClampsToZeroGuardian() { // Requirement of health not going under 0.
        Combatant unit = new Guardian();
        unit.takeDamage(200);
        assertEquals(0, unit.getHealth());
    }
    @Test void strikerHealthClamp() { // requirement of health not going above maxHealth.
        Combatant unit = new Striker();
        unit.takeDamage(10);
        unit.recover();
        assertEquals(80, unit.getHealth());
    }
    @Test void guardianPowerOnce() { // change of attackDamage after applying POWER once.
        Combatant unit = new Guardian();
        unit.power();
        assertEquals(10, unit.attackDamage());
    }
    @Test void standardSpecialResources() { // Special not working for < 3 resources.
        Combatant unit = new Standard(100, 100);
        assertEquals(5, unit.getResources());
        Combatant dummy = new Standard(30, 30);
        unit.specialAttack(dummy);
        assertEquals(2, unit.getResources());
        assertEquals(15, dummy.getHealth());
    }
    @Test void secondSpecialWith2() { // special not working for 2 resources.
        Combatant unit = new Standard(100, 100);
        Combatant dummy = new Standard(30, 30);
        unit.specialAttack(dummy);
        assertEquals(2, unit.getResources());
        unit.specialAttack(dummy);
        assertEquals(2, unit.getResources());
        assertEquals(15, dummy.getHealth()); 
    }
    @Test void independentEnemies() { // damaging one enemy doesnt affect the other's health, even if constructing after the attack. 
        Combatant enemy1 = new Standard(30, 30);
        enemy1.takeDamage(10);
        Combatant enemy2 = new Standard(45, 45);
        assertEquals(20, enemy1.getHealth());
        assertEquals(45, enemy2.getHealth());
    }
    @Test void rewardAttemptedTwice() { // imitating the reward system, and showing that we cant pick a reward twice.
        // Imitates the reward system from main
        Combatant unit = new Guardian();
        boolean rewardClaimed = false;

        if (!rewardClaimed) {
            unit.power();
            rewardClaimed = true;
        }

        assertEquals(10, unit.attackDamage());
        assertEquals(true, rewardClaimed);

        boolean secondAccepted = false;
        if (!rewardClaimed) {
            unit.power();
            rewardClaimed = true;
            secondAccepted = true;
        }

        assertEquals(false, secondAccepted);
        assertEquals(10, unit.attackDamage());
        
    }
    @Test void secondEncounterAfterPower() { // power stays after the 1st encounter.
        Combatant unit = new Striker();
        Combatant enemy1 = new Standard(30, 30);

        unit.attack(enemy1);
        assertEquals(18, enemy1.getHealth());

        unit.power();
        assertEquals(14, unit.attackDamage());

        Combatant enemy2 = new Standard(45, 45);
        unit.attack(enemy2);
        
        assertEquals(14, unit.attackDamage());
        assertEquals(31, enemy2.getHealth());
    }
    @Test void defendAppliesOnlyToNextHit() { // defense only applies to next hit, and clears after it.
        Combatant unit = new Guardian();
        Combatant enemy = new Standard(30 ,30);

        unit.defend();
        assertEquals(7, unit.getDefense());

        enemy.attack(unit);
        assertEquals(127, unit.getHealth());

        assertEquals(0, unit.getDefense());
        enemy.attack(unit);

        assertEquals(0, unit.getDefense());
        assertEquals(117, unit.getHealth());
    }
    // four boundary tests.
    // Two Partitions:
    //  Healing Cap: when missing atleast 25HP, the player gets healed for 25HP. when missing less than 25HP, we get healed
    //  the amount we need to get to full HP, and if were full HP, we dont get healed at all.
    //  Reward Availability: if we won the 1st encounter, we get to choose a reward. if we lost, the adventure ends.
    //  if we already claimed a reward, prompting "REC" or "POW" will result in an invalid input.
    // Using the Mutation of changing the guardian's defense from 7 to 5, test such as guardianDefenseBlocksSeven will fail, as we
    // will get 125 hp rather than 127.
    // Tests involving guardian's HP clamping.
    @Test void guardian1HP() {
        Combatant unit = new Guardian();
        unit.takeDamage(129);
        assertEquals(1, unit.getHealth());
    }
    @Test void guardian0HP() {
        Combatant unit = new Guardian();
        unit.takeDamage(130);
        assertEquals(0, unit.getHealth());
    }
    @Test void guardianNegativeHP() {
        Combatant unit = new Guardian();
        unit.takeDamage(131);
        assertEquals(0, unit.getHealth());
    }
    // Tests involving Striker's Healing Clamp.
    @Test void strikerMissingLessThan25HP() {
        Combatant unit = new Striker();
        unit.takeDamage(1);
        unit.recover();
        assertEquals(80, unit.getHealth());
    }
    @Test void strikerMissingExactlyOrMoreThan25HP() {
        Combatant unit = new Striker();
        unit.takeDamage(25);
        unit.recover();
        assertEquals(80, unit.getHealth());

        unit.takeDamage(30);
        unit.recover();
        assertEquals(75, unit.getHealth());
    }
    @Test void strikerNotMissingAnyHealth() {
        Combatant unit = new Striker();
        unit.recover();
        assertEquals(80, unit.getHealth());
    }
    
    @Test void beforeAndAfterUpgrade() {
        Combatant before = new Guardian();
        Combatant after = new Guardian();
        after.power();
        assertEquals(before.baseAttack() + 2, after.attackDamage());
        assertEquals(before.getHealth(), after.getHealth()); // guardian's baseHealth is its maxHealth.
    }

    // one metamorphic test: two units with different healths go through the same damage sequences:
    @Test void damageSequences() {
        Combatant unit1 = new Standard(100, 100);
        Combatant unit2 = new Standard(130, 130);
        int delta = unit2.getHealth() - unit1.getHealth();

        unit1.defend();
        unit2.defend();

        unit1.takeDamage(55);
        unit2.takeDamage(55);

        unit1.takeDamage(25);
        unit2.takeDamage(25);

        assertEquals(delta, unit2.getHealth() - unit1.getHealth());
    }

    // Week 5

    @Test void iteratesEventsInInsertionOrder() {
        EventJournal<AdventureEvent> journal = new EventJournal<>();
        DamageEvent dmg = new DamageEvent(1, "Actor", "Target", "actionType", 15, 15);
        RewardEvent rwd = new RewardEvent(1, "Actor", Reward.POW, 2);

        journal.append(dmg);
        journal.append(rwd);

        assertEquals(2, journal.size());

        Iterator<AdventureEvent> it = journal.iterator();
        assertEquals(it.hasNext(), true);
        assertEquals(dmg, it.next());
        assertEquals(it.hasNext(), true);
        assertEquals(rwd, it.next());
        assertEquals(it.hasNext(), false);

    }
}
