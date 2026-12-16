package guru.qa.view;

import guru.qa.model.UserOrder;
import guru.qa.repository.OrderRepository;

public class CartUiImpl implements CartUi {

    private final PizzaUi pizzaUi;
    private final OrderRepository orderRepository;

    public CartUiImpl(OrderRepository orderRepository, PizzaUi pizzaUi) {
        this.pizzaUi = pizzaUi;
        this.orderRepository = orderRepository;
    }

    @Override
    public void printSummary(UserOrder userOrder) {
        pizzaUi.printOrderPrice(userOrder.totalPrice());
        pizzaUi.printOrders(orderRepository.findOrdersByUser(userOrder.getUser()).get());
    }
}
