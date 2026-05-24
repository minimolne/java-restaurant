package restaurant;

import java.util.Scanner;

public class foodOrders extends foodMenu {

    Scanner input = new Scanner(System.in);

    protected int[] orderItem = new int[10];
    protected int[] orderQty = new int[10];

    protected int count = 0;
    protected double total = 0;

    // Method for ordering food
    public void orderFood() {

        int choice;

        do {

            System.out.print("Enter Food Number: ");
            orderItem[count] = input.nextInt();

            System.out.print("Enter Quantity: ");
            orderQty[count] = input.nextInt();

            int index = orderItem[count] - 1;

            total = total + (price[index] * orderQty[count]);

            count++;

            System.out.print("Order More? (1 = Yes / 0 = No): ");
            choice = input.nextInt();

        } while(choice == 1);
    }
}