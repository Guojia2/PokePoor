package ca.uwo.group69.pokepoor.data.inventory;

public class InventoryItem {
    private String name;
    private String description;
    private int quantity;

    public InventoryItem(int quantity) {
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "IventoryItem{" +
                "name='" + name + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}