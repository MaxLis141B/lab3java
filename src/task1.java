import java.util.Date;

public class task1 {
    public static abstract class Product{
        protected Date created_at;
        protected int id;
        protected String name;
        protected int quantity;
        abstract public void show();
    }
    public static class Detail extends Product {
        private String material;
        public Detail(int id, String material, int quantity, String name) {
            this.id = id;
            this.material = material;
            this.name = name;
            this.quantity = quantity;
            this.created_at = new Date();
        }
        @Override
        public void show() {
            IO.println(String.format("ID: %d", id));
            IO.println(String.format("Name: %s", name));
            IO.println(String.format("Material: %S", material));
            IO.println(String.format("Quantity: %d", quantity));
            IO.println(String.format("Created at: %s", created_at));
        }
    }
    public static class Mechanism extends Product {
        private String type;
        public Mechanism(int id, String name, int quantity, String type) {
            this.id = id;
            this.name = name;
            this.created_at = new Date();
            this.quantity = quantity;
            this.type = type;
        }
        @Override
        public void show() {
            IO.println(String.format("ID: %d", id));
            IO.println(String.format("Name: %s", name));
            IO.println(String.format("Type: %s", type));
            IO.println(String.format("Quantity: %d", quantity));
            IO.println(String.format("Created at: %s", created_at));
        }
    }
    public static class MechanicalUnit extends Product {
        private int count_of_connections;
        public MechanicalUnit(int id, String name, int quantity,  int count_of_connections) {
            this.id = id;
            this.name = name;
            this.quantity = quantity;
            this.count_of_connections = count_of_connections;
            this.created_at = new Date();
        }
        @Override
        public void show() {
            IO.println(String.format("ID: %d", id));
            IO.println(String.format("Name: %s", name));
            IO.println(String.format("Quantity: %d", quantity));
            IO.println(String.format("Created at: %s", created_at));
            IO.println(String.format("Count of connections: %d", count_of_connections));
        }
    }
    public static void task1() {
        Product[] products = new Product[3];

        products[0] = new Detail(101, "Steel", 50, "Bolt");
        products[1] = new Mechanism(205, "Gearbox", 5, "Transmission");
        products[2] = new MechanicalUnit(307, "Robot Arm", 2, 12);

        for (Product p : products) {
            p.show();
        }
    }
}
