package store;

public class Store {
    Product[] products = new Product[50];
    int count = 0;

    public void add(String name, double price, int quantity) {
        if (count < products.length) {
            products[count++] = new Product(name, price, quantity);
        }
    }

    public void delete(String name) {
        for (int i = 0; i < count; i++) {
            if (products[i].name.equalsIgnoreCase(name)) {
                for (int j = i; j < count - 1; j++) {
                    products[j] = products[j + 1];
                }
                products[--count] = null;
                break;
            }
        }
    }

    public Product search(String name) {
        for (int i = 0; i < count; i++) {
            if (products[i].name.equalsIgnoreCase(name)) {
                return products[i];
            }
        }
        return null;
    }

    public String list() {
        if (count == 0) return "No products available";

        String result = "";
        for (int i = 0; i < count; i++) {
            result += (i + 1) + ") " +
                    products[i].name + " | " +
                    products[i].price + " | " +
                    products[i].quantity + "\n";
        }
        return result;
    }
}
