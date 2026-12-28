package AssignemntDay14.Set2;



interface HasId {
    String getId();
}

public class Product implements HasId, Comparable<Product> {
    String sku;
    String name;
    String category;
    int stock;

    public Product(String sku, String name, String category, int stock) {
        this.sku = sku;
        this.name = name;
        this.category = category;
        this.stock = stock;
    }

    @Override
    public String getId() {
        return sku;
    }

    @Override
    public int compareTo(Product p) {
        int c = category.compareTo(p.category);

        if (c == 0) {
            c = Integer.compare(p.stock, stock);
        }

        if (c == 0) {
            c = name.compareTo(p.name);
        }

        return c;
    }

    @Override
    public String toString() {
        return sku + " " + name + " " + category + " Stock: " + stock;
    }
}
