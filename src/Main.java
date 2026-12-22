public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Keyboard");
        products[0].setCategory("Peripherals");
        products[0].setPrice(24000.0);

        products[1] = new Product("Desk Lamp", "Lighting", 12500.0);

        products[2] = new Product();
        products[2].setName("Thermos");
        products[2].setCategory("Kitchen");
        products[2].setPrice(8900.0);

        products[3] = new Product("Webcam", "Electronics", 31000.0);
        products[4] = new Product("Mouse pad", "Accessories", 4500.0);

        System.out.print("===== PRODUCT MANAGEMENT SYSTEM =====\n\n");

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}