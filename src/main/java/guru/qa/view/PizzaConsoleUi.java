package guru.qa.view;

import guru.qa.model.Pizza;
import guru.qa.model.UserOrder;

import java.util.List;
import java.util.Scanner;

public class PizzaConsoleUi implements PizzaUi {

    private final Scanner sc = new Scanner(System.in);

    @Override
    public String askUsername() {
        System.out.println("Username:");
        return sc.nextLine();
    }

    @Override
    public String askPassword() {
        System.out.println("Password:");
        return sc.nextLine();
    }

    @Override
    public void showError(String message) {
        System.out.println(message);
        System.exit(0);
    }

    @Override
    public void printMenu(List<Pizza> menu) {
        System.out.println(menu);
    }

    @Override
    public String askPickPizza() {
        System.out.println("Pick pizza from menu: ");
        return sc.nextLine();
    }

    @Override
    public boolean isContinue() {
        System.out.println("Would you like to continue: y/n");
        return (!"n".equals(sc.nextLine()));
    }

    @Override
    public void printOrderPrice(int orderPrice) {
        System.out.println("Please pay for delivery: " + orderPrice);
    }

    @Override
    public void printOrders(List<UserOrder> userOrders) {
        System.out.println(userOrders);
    }
}
