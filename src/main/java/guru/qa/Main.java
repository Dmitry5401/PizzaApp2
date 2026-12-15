package guru.qa;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Map<String, String> users = Map.of(
            "dima", "123",
            "elena", "321");

        Map<String, Integer> menu = Map.of(
            "peperoni", 850,
            "margarita", 600);

        Map<String, List<String>> orders = new HashMap<>();

        Scanner sc = new Scanner(System.in);
        System.out.println("Username:");
        String username = sc.nextLine();

        System.out.println("Password:");
        String password = sc.nextLine();
        List<String> userOrder = new ArrayList<>();
        if (!Objects.equals(password, users.get(username))) {
            System.out.println("Bad credentials");
        }

        menu.forEach((k, v) -> System.out.println(k + ", price; " + v));

        boolean orderDone = false;
        int orderPrice = 0;

        while (!orderDone) {
            System.out.println("Pick pizza:");
            String pizzaName = sc.nextLine();
            Integer priceFromMenu = menu.get(pizzaName);
            if (priceFromMenu == null) {
                System.out.println("Pizza with name: " + pizzaName + "not found");
            } else {
                orderPrice = orderPrice + priceFromMenu;
                userOrder.add(pizzaName);
                System.out.println("Would you like to continue: y/n");
                if ("n".equals(sc.nextLine())) {
                    orderDone = true;
                }
            }
        }
        orders.put(username, userOrder);
        System.out.println("Please pay for delivery: " + orderPrice);
        System.out.println(username + " orders: " + orders.get(username));
    }
}
