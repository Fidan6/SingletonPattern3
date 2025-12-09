public class Customer implements ProductObserver {
    String CustomerName;
    public Customer(String customerName) {
        this.CustomerName = customerName;
    }

    @Override
    public void update(String productName, double newPrice) {

        System.out.println("Hörmətli " + CustomerName + ", " +
                productName + " məhsulunun yeni qiyməti: " +
                newPrice + " AZN");

}   }
