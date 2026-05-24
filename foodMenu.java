package restaurant;

public class foodMenu {

    // Menu arrays
    protected int[] itemNo = {
        1,2,3,4,5,6,7,8,9,10,
        11,12,13,14,15,16,17,18,19,20,21,22
    };

    protected String[] foodName = {
        "Phnom Penh rice noodle",
        "Khmer Boat noodle",
        "Inside Pork Noodle",
        "Beef Noodle",
        "Beef Stew",
        "Beef Stew Only",
        "Porridge",
        "Seafood Porridge",
        "Seafood Fried Noodle",
        "Seafood Crispy Egg Noodle",
        "Rice Pizza ",
        "Stuffed",
        "Crispy Chicken with Fried Rice",
        "Pork Chop with Rice",
        "Steam Chicken with Yellow Rice",
        "Beef Lok Lak with Rice",
        "Chicken Lemon Grass with Rice",
        "X.O Fried Rice",
        "Chicken Ginger with Rice",
        "Crispy Pork Intestine with Rice",
        "Chinese Broccoli with Rice",
        "Beef Stick with Rice"
    };

    protected double[] price = {
        3.75,3.75,6.50,3.75,3.75,4.75,
        3.75,3.75,5.25,5.25,5.25,5.25,
        5.25,5.25,5.75,5.25,5.75,6.95,
        5.75,5.75,5.75,6.25
    };

    // Display menu
    public void showMenu() {

        System.out.println("============== YUMMY FOOD MENU ==============");

        for(int i = 0; i < foodName.length; i++) {

            System.out.println(
                itemNo[i] + ". " +
                foodName[i] +
                " ---- $" + price[i]
            );
        }

        System.out.println("=============================================");
    }
}