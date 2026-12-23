public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        Product p1 = new Product();
        p1.setName("Keyboard");
        p1.setCategory("Peripherals");
        p1.setPrice(42000.0);
        products[0] = p1;

        products[1] = new Product("Smartphone", "Electronics", 310000.0);

        Product p3 = new Product();
        p3.setName("Desk Lamp");
        p3.setCategory("Lighting");
        p3.setPrice(12500.0);
        products[2] = p3;

        products[3] = new Product("Coffee Maker", "Appliances", 68000.0);

        products[4] = new Product("Running Shoes", "Footwear", 54000.0);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}