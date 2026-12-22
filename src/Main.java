public class Main {
    public static void main(String[] args) {
        Product[] products=new Product[5];

        products[0]=new Product();
        products[0].setName("Thermos");
        products[0].setCategory("Kitchen");
        products[0].setPrice(14500.0);

        products[1]=new Product("Mechanical Keyboard", "Peripherals", 38900.0);

        products[2]=new Product();
        products[2].setName("Desk Lamp");
        products[2].setCategory("Lighting");
        products[2].setPrice(12800.0);

        products[3]=new Product("USB-C Hub", "Adapters", 19400.0);

        products[4]=new Product("Wireless Mouse", "Peripherals", 21500.0);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        for(int i = 0; i < products.length; i++){
            System.out.println(products[i]);
        }
    }
}