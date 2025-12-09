import java.util.ArrayList;
import java.util.List;

public class Product {

    private String name;
    private double price;

    private List<ProductObserver> observers = new ArrayList<>();

    public Product(String name) {
        this.name = name;
    }

    public void addObserver(ProductObserver observer) {
        observers.add(observer);
    }


    public void removeObserver(ProductObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (ProductObserver observer : observers) {
            observer.update(name, price);
        }
    }


    public void setPrice(double newPrice) {
        this.price = newPrice;
        notifyObservers();
    }
}