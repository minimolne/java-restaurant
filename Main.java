package restaurant;

public class Main {

    public static void main(String[] args) {

        paymentReceipt obj = new paymentReceipt();

        obj.showMenu();

        obj.orderFood();

        obj.printReceipt();
    }
}