public class Company {
  public static void main(String[] args) {
    
    // Name: Abdiaziz Mohamud Mohamed >> ID: C1230381
    
    Product s1 = new Product(1, "Mobile", 100.0, 20);
    Product s2 = new Product(2, "Laptop", 300, 10);

    System.out.println("Product id: " + s1.getId());
    System.out.println("Product name: " + s1.getName());
    System.out.println("Product price: "+ s1.getPrice());
    System.out.println("Product discount: " + s1.getDiscount());
    System.out.println();
    s1.priceAfterDiscount();
    s1.finalPrice();
    s1.display();
    System.out.println("**************************************");

    System.out.println("Product id: " + s2.getId());
    System.out.println("Product name: " + s2.getName());
    System.out.println("Product price: "+ s2.getPrice());
    System.out.println("Product discount: " + s2.getDiscount());
    System.out.println();
    s2.priceAfterDiscount();
    s2.finalPrice();
    s2.display();
    System.out.println("**************************************");


  }
}
