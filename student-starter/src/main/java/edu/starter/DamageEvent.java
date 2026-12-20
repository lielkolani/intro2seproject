package edu.starter;

public class DamageEvent extends AdventureEvent{

        private final String actor;
        private final String target;
        private final String actionType;
        private final int nominalDamage;
        private final int actualDamage;

        public DamageEvent(int encounterNumber, String actor, String target, String actionType, int nominalDamage, int actualDamage) {
            super(encounterNumber);
            this.actor = actor;
            this.target = target;
            this.actionType = actionType;
            this.nominalDamage = nominalDamage;
            this.actualDamage = actualDamage;

        }
        public String actor() { return actor; }
        public String target() { return target; }
        public String actionType() { return actionType; }
        public int nominalDamage() { return nominalDamage; }
        public int actualDamage() { return actualDamage; }

        @Override
        public String description() {
            return "Encounter " + encounterNumber() + ": " + actor + " used " + actionType + " on " + target + " (nominal " + nominalDamage + ", actual " + actualDamage + ")";
        }
    }
