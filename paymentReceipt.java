package restaurant;

public class paymentReceipt extends foodOrders {

    public void printReceipt() {

        double discount;
        double netAmount;
        double payment;
        double balance;

        discount = total * 0.05;
        netAmount = total - discount;

        System.out.println("\n");
        System.out.println("==============================================");
        System.out.println("         Yummy Food Restaurant");
        System.out.println("            Phnom Penh, Cambodia");
        System.out.println("==============================================");

        System.out.printf("%-5s %-35s %-5s %-8s\n",
                "No", "Food", "Qty", "Amount");

        System.out.println("------------------------------------------------");

        for(int i = 0; i < count; i++) {

            int index = orderItem[i] - 1;

            double amount = price[index] * orderQty[i];

            System.out.printf("%-5d %-35s %-5d $%.2f\n",
                    orderItem[i],
                    foodName[index],
                    orderQty[i],
                    amount);
        }

        System.out.println("------------------------------------------------");

        System.out.printf("Total      : $%.2f\n", total);
        System.out.printf("Discount   : 5%%\n");
        System.out.printf("Net Amount : $%.2f\n", netAmount);

        payment = 50.00;

        System.out.printf("Payment    : $%.2f\n", payment);

        balance = payment - netAmount;

        System.out.printf("Balance    : $%.2f\n", balance);

        System.out.println("==============================================");
        System.out.println("Thank You, Please come again!");
    }
}