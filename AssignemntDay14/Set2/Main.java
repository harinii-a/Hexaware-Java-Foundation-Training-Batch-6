package AssignemntDay14.Set2;


import java.util.*;

class Repository<T extends HasId> {
    HashMap<String, T> data = new HashMap<>();

    void add(T obj) {
        data.put(obj.getId(), obj);
    }

    void update(T obj) {
        data.put(obj.getId(), obj);
    }

    void remove(String id) {
        data.remove(id);
    }

    Collection<T> getAll() {
        return data.values();
    }
}

public class Main {
    public static void main(String[] args) {

        //HashMap inventory

        Repository<Product> inventory = new Repository<>();

        inventory.add(new Product("P101", "Laptop", "Electronics", 5));
        inventory.add(new Product("P102", "Mouse", "Electronics", 20));

        inventory.update(new Product("P101", "Laptop", "Electronics", 2));
        inventory.remove("P104");

        System.out.println("INVENTORY");
        for (Product p : inventory.getAll()) {
            System.out.println(p);
        }

        System.out.println("\nLOW STOCK");
        for (Product p : inventory.getAll()) {
            if (p.stock < 5) {
                System.out.println(p);
            }
        }

        //Comparable and Comparator

        List<Product> products = new ArrayList<>(inventory.getAll());
        Collections.sort(products);

        System.out.println("\nCOMPARABLE SORT");
        products.forEach(System.out::println);
        products.sort(Comparator.comparing((Product p) -> p.name));

        System.out.println("\nCOMPARATOR SORT");
        products.forEach(System.out::println);

        //ArrayDeque recent activity

        ArrayDeque<String> activity = new ArrayDeque<>();

        for (int i = 1; i <= 12; i++) {
            activity.addLast("Stock movement " + i);

            if (activity.size() > 10) {
                activity.removeFirst();
            }
        }

        System.out.println("\nRECENT 10 MOVEMENTS");
        System.out.println(activity);

        //Generic Repository

        Repository<Supplier> suppliers = new Repository<>();

        suppliers.add(new Supplier("S101", "ABC Suppliers"));
        suppliers.add(new Supplier("S102", "XYZ Suppliers"));

        System.out.println("\nSUPPLIERS");
        for (Supplier s : suppliers.getAll()) {
            System.out.println(s);
        }

        //Autoboxing and Integer cache

        int num = 100;
        Integer a = num;
        Integer b = 100;

        System.out.println("\nAUTOBOXING");
        System.out.println(a);

        System.out.println("\nINTEGER CACHE");
        System.out.println(a == b);
        System.out.println(a.equals(b));

        Integer x = 200;
        Integer y = 200;

        System.out.println(x == y);
        System.out.println(x.equals(y));
    }
}

