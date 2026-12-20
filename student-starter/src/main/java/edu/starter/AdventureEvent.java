package edu.starter;

abstract class AdventureEvent {
    private final int encounterNumber;
    
    public AdventureEvent(int encounterNumber) {        
        this.encounterNumber = encounterNumber;
    }
    public int encounterNumber() {
        return encounterNumber;
    }
    abstract String description();
}
