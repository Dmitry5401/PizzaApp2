package guru.qa;

import guru.qa.model.User;
import guru.qa.model.UserOrder;
import guru.qa.repository.*;
import guru.qa.view.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        UserRepository userRepository = new InMemoryUserRepository();
        MenuRepository menuRepository = new InMemoryMenuRepository();
        OrderRepository orderRepository = new InMemoryOrderRepository();

        //PizzaUi pizzaUi = new PizzaConsoleUi();
        PizzaUi pizzaUi = new PizzaSwingUi();

        LoginUI loginUI = new LoginUiImpli(
            userRepository,
            pizzaUi
        );

        MenuUi menuUi = new MenuUiImpl(
            menuRepository,
            orderRepository,
            pizzaUi
        );

        CartUi cartUi = new CartUiImpl(
            orderRepository,
            pizzaUi
        );

        User user = loginUI.doLogin();
        UserOrder order = menuUi.doOrder(user);
        cartUi.printSummary(order);
    }
}