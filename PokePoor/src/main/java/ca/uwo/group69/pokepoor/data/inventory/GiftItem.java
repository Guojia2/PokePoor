package ca.uwo.group69.pokepoor.data.inventory;

import ca.uwo.group69.pokepoor.data.enums.inventory.GiftType;

public class GiftItem extends InventoryItem {
    private final int healthBonus;

    public GiftItem(int quantity, GiftType giftType) throws IllegalArgumentException {
        super(quantity);
        switch (giftType) {
            case BRUSH -> {
                setName(giftType.getDisplayName());
                setDescription("A brush to keep your Pokemon clean.");
                this.healthBonus = 5;
            }
            case TOY -> {
                setName(giftType.getDisplayName());
                setDescription("A toy to keep your Pokemon entertained.");
                this.healthBonus = 10;
            }
            case null, default -> throw new IllegalArgumentException("Invalid GiftType: " + giftType);
        }
    }

    public int getHealthBonus() {
        return healthBonus;
    }

    @Override
    public String toString() {
        return "GiftItem{" +
                "name='" + getName() + '\'' +
                ", quantity=" + getQuantity() +
                ", description='" + getDescription() + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof GiftItem other)) return false;

        // GiftItem equality is determined only by name
        return getName().equals(other.getName());
    }
}