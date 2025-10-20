// Name: Abdiaziz Mohamud Mohamed >> ID: C1230381
class Product {
    private int id;
    private String name;
    private double price;
    private double discount;
    private double vatRate = 2;
    double finalVatPrice;
    double discountPrice;


    Product(int id, String name, double price, double discount){
      this.id = id;
      this.name = name;
      this.price = price;
      this.discount = discount;
    }

    public int getId(){
      return id;
    }

    public String getName(){
      return name;
    }

    public double getDiscount() {
      return discount;
    }

    public double getPrice() {
      return price;
    }


    public double priceAfterDiscount(){
         discount = price - (price * discount / 100);
         discountPrice = discount;
         return discountPrice;
    }



    public double finalPrice(){
        double discountedPrice = discountPrice;
        double vat = discountedPrice * (vatRate / 100);
        finalVatPrice = discountedPrice + vat;
        return finalVatPrice;
    }
    void display(){
      System.out.println(name + ":"+ " " + price + ", after discount: " + discount + ", final price with VAT " + finalVatPrice);
    }
  }
