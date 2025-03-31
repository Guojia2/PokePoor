package ca.uwo.group69.pokepoor.data.enums.inventory;

public enum GiftType {
    BRUSH("Brush"),
    TOY("Toy"),
    DUMBBELL("Dumbbell");

    private final String displayName;

    GiftType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
