package ca.uwo.group69.pokepoor.data.enums.pet;

public enum PetType {
    CHARIZARD("Charizard"),
    MIKU("Miku"),
    CERBERUS("Cerberus"),
    SQUIRREL("Squirrel"),
    FANCY("Fancy"),
    WALLET("Wallet"),;

    private final String displayName;

    PetType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }


}

