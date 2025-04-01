package ca.uwo.group69.pokepoor.data.enums.inventory;

public enum GiftType {
    BRUSH("Brush", "A brush to keep your Pokemon clean.", 5),
    TOY("Toy", "A toy to keep your Pokemon entertained.", 10),
    DUMBBELL("Dumbbell", "A dumbbell to keep your Pokemon strong.", 15),;

    private final String name;
    private final String description;
    private final int happinessPoints;
    GiftType(String name, String description, int happinessPoints) {
        this.name = name;
        this.description = description;
        this.happinessPoints = happinessPoints;
    }
    public String getDisplayName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public int getHappinessPoints() {
        return happinessPoints;
    }
}
