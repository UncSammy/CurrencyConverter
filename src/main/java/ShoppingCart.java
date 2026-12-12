
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {

    private List<Item> items = new ArrayList<>();

    private static class Item {
        String name;
        double price;

        Item(String name, double price) {
            this.name = name;
            this.price = price;
        }
    }

    public void addItem(String name, double price) {
        items.add(new Item(name, price));
    }

    public void removeItem(String name) {
        items.removeIf(item -> item.name.equals(name));
    }

    public int getItemCount() {
        return items.size();
    }

    public double calculateTotal() {
        double total = 0;

        for (Item item : items) {
            total += item.price;
        }

        return total;
    }
}
