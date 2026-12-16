package guru.qa.view;

import guru.qa.model.Pizza;
import guru.qa.model.User;
import guru.qa.model.UserOrder;
import guru.qa.repository.MenuRepository;
import guru.qa.repository.OrderRepository;

import java.util.Optional;

public class MenuUiImpl implements MenuUi{

    private final MenuRepository menuRepository;
    private final OrderRepository orderRepository;
    private final PizzaUi pizzaUi;

    public MenuUiImpl(MenuRepository menuRepository, OrderRepository orderRepository, PizzaUi orderRepository1) {
        this.menuRepository = menuRepository;
        this.orderRepository = orderRepository;
        this.pizzaUi = orderRepository1;
    }

    @Override
    public UserOrder doOrder(User user) {
        pizzaUi.printMenu(menuRepository.allMenu());

        boolean orderDone = false;
        int orderPrice = 0;
        UserOrder userOrder = new UserOrder(user);

        while (!orderDone) {
            String pizzaName = pizzaUi.pickPizza();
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
        return userOrder;
    }
}
