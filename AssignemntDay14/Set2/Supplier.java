package AssignemntDay14.Set2;


public class Supplier implements HasId {
    String id;
    String name;

    public Supplier(String id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return id + " " + name;
    }
}
