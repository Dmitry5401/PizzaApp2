package guru.qa;

import guru.qa.model.Pizza;
import guru.qa.model.User;
import guru.qa.model.UserOrder;
import guru.qa.repository.*;
import guru.qa.view.PizzaConsoleUi;
import guru.qa.view.PizzaUi;

import java.util.Objects;
import java.util.Optional;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        UserRepository userRepository = new InMemoryUserRepository();
        MenuRepository menuRepository = new InMemoryMenuRepository();
        OrderRepository orderRepository = new InMemoryOrderRepository();

        PizzaUi pizzaUi = new PizzaConsoleUi();

        String username = pizzaUi.askUsername();
        String password = pizzaUi.askPassword();

        Optional<User> userByName = userRepository.findByUsername(username);
        User user = null;
        if (userByName.isEmpty() || !Objects.equals(userByName.get().getPassword(), password)) {
            pizzaUi.showError("Bad credentials :");
        } else {
            user = userByName.get();
        }

        pizzaUi.printMenu(menuRepository.allMenu());

        boolean orderDone = false;
        int orderPrice = 0;
        UserOrder userOrder = new UserOrder(user);

        while (!orderDone) {
            String pizzaName = pizzaUi.askPickPizza();
            Optional<Pizza> pizzaByName = menuRepository.findByName(pizzaName);
            if (pizzaByName.isEmpty()) {
                pizzaUi.showError("Pizza with name: " + pizzaName + " not found");
            } else {
                orderPrice = orderPrice + pizzaByName.get().getPrice();
                userOrder.getPizzas().add(pizzaByName.get());
                if (!pizzaUi.isContinue()) {
                    orderDone = true;
                }
            }
        }
        orderRepository.saveOrder(userOrder);

        pizzaUi.printOrderPrice(orderPrice);
        pizzaUi.printOrders(orderRepository.findOrdersByUser(user).get());
    }
}