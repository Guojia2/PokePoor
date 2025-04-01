package ca.uwo.group69.pokepoor.data.inventory;

import ca.uwo.group69.pokepoor.data.enums.inventory.FoodType;
import ca.uwo.group69.pokepoor.data.enums.inventory.GiftType;


public class InventoryItem {
    private final String name;
    private final String description;
    private int happinessModifier = 0;
    private int fullNessModifier = 0;
    private int quantity;

    public InventoryItem(int quantity, GiftType giftType, FoodType foodType) throws IllegalArgumentException {
        // If both giftType and foodType are null, throw an exception
        if (giftType == null && foodType == null) {
            throw new IllegalArgumentException("Both giftType and foodType cannot be null");
        }
        // If both giftType and foodType are not null, throw an exception
        else if (giftType != null && foodType != null) {
            throw new IllegalArgumentException("Both giftType and foodType cannot be non-null");
        }
        else if (giftType != null) {
            this.name = giftType.getDisplayName();
            this.description = giftType.getDescription();
            this.happinessModifier = giftType.getHappinessPoints();
        } else {
            this.name = foodType.getDisplayName();
            this.description = foodType.getDescription();
            this.fullNessModifier = foodType.getHungerPoints();
        }
    }

    public String getItemName() {
        return name;
    }

    public String getItemDescription() {
        return description;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getHappinessModifier() {
        return happinessModifier;
    }

    public int getFullNessModifier() {
        return fullNessModifier;
    }

    @Override
    public String toString() {
        return "IventoryItem{" +
                "name='" + name + '\'' +
                ", quantity=" + quantity +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        InventoryItem that = (InventoryItem) obj;
        return name.equals(that.name);
    }
}