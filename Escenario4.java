import java.util.HashMap;

class Product {
    String code;
    String name;
    int stock;

    Product(String code, String name, int stock) {
        this.code = code;
        this.name = name;
        this.stock = stock;
    }
}

public class InventorySystem {

    private Map<String, Product> inventory = new HashMap<>();

    public void addProduct(String code, String name, int stock) {
        inventory.put(code, new Product(code, name, stock));
    }

    public void updateStock(String code, int quantityChange) {
        if (inventory.containsKey(code)) {
            inventory.get(code).stock += quantityChange;
        }
    }

    public List<Product> generateLowStockReport() {
        List<Product> result = new ArrayList<>();
        for (Product p : inventory.values()) {
            if (p.stock < 5) {
                result.add(p);
            }
        }
        return result;
    }
}