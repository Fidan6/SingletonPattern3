//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Product laptop = new Product("Laptop");


        Customer ali = new Customer("Ali");
        Customer vali = new Customer("Vali");


        laptop.addObserver(ali);
        laptop.addObserver(vali);


        laptop.setPrice(2500.0);
    }
    }
