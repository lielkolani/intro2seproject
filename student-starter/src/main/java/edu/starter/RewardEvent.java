package edu.starter;

public class RewardEvent extends AdventureEvent{

        private final String recipient;
        private final Reward selectedReward;
        private final int actualRewardValue;

        public RewardEvent(int encounterNumber, String recipient, Reward selectedReward, int actualReward) {
            super(encounterNumber);
            this.recipient = recipient;
            this.selectedReward = selectedReward;
            this.actualRewardValue = actualReward;    
        }

        public String recipient() { return recipient; }
        public Reward selectedReward() { return selectedReward; }
        public int actualReward() { return actualRewardValue; }
        
        @Override
        public String description() {
            return switch(selectedReward) {
                case Reward.POW -> "Encounter " + encounterNumber() + ": " + recipient + " selected POWER. Attack increased by " + actualRewardValue + ".";   
                case Reward.REC -> "Encounter " + encounterNumber() + ": " + recipient + " selected RECOVERY. " + actualRewardValue + " health restored.";
            };
        }
}
