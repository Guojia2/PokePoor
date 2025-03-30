package ca.uwo.group69.pokepoor.data.enums.inventory;

public enum FoodType {
    APPLE("Apple"),
    BANANA("Banana");

    private final String name;
    FoodType(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
}
