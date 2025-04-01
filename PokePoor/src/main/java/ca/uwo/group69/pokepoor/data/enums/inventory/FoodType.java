package ca.uwo.group69.pokepoor.data.enums.inventory;

public enum FoodType {
    APPLE("Apple", "A delicious apple.", 5),
    BANANA("Banana", "A ripe banana.", 10),
    COCONUT("Coconut", "A ripe coconut.", 15),;

    private final String name;
    private final String description;
    private final int hungerPoints;
    FoodType(String name, String description, int hungerPoints) {
        this.name = name;
        this.description = description;
        this.hungerPoints = hungerPoints;
    }
    public String getDisplayName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public int getHungerPoints() {
        return hungerPoints;
    }
}
