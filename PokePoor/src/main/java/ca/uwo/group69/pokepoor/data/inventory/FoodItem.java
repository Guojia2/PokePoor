package ca.uwo.group69.pokepoor.data.inventory;

import ca.uwo.group69.pokepoor.data.enums.inventory.FoodType;

public class FoodItem extends InventoryItem {
    private final int fullnessBonus;

    public FoodItem(int quantity, FoodType foodType) throws IllegalArgumentException {
        super(quantity);
        switch (foodType) {
            case APPLE -> {
                this.fullnessBonus = 5;
                setName(foodType.getName());
                setDescription("A delicious apple.");
            }
            case BANANA -> {
                this.fullnessBonus = 10;
                setName(foodType.getName());
                setDescription("A ripe banana.");
            }
            case COCONUT -> {
                this.fullnessBonus = 15;
                setName(foodType.getName());
                setDescription("A ripe coconut.");
            }
            case null, default -> throw new IllegalArgumentException("Invalid FoodType: " + foodType);
        }
    }

    public int getFullnessBonus() {
        return fullnessBonus;
    }

    @Override
    public String toString() {
        return "FoodItem{" +
                "name='" + getName() + '\'' +
                ", quantity=" + getQuantity() +
                ", description=" + getDescription() +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof FoodItem other)) return false;

        // FoodItem equality is determined only by name
        return getName().equals(other.getName());
    }
}