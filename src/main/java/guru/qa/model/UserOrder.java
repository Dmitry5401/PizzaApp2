package guru.qa.model;

import java.util.ArrayList;
import java.util.List;

public class UserOrder {

    private final User user;
    private final List<Pizza> pizzas;

    public UserOrder(User user, List<Pizza> pizzas) {
        this.user = user;
        this.pizzas = List.copyOf(pizzas);
    }

    public UserOrder(User user) {
        this.user = user;
        this.pizzas = new ArrayList<>();
    }

    public User getUser() {
        return user;
    }

    public List<Pizza> getPizzas() {
        return pizzas;
    }

    public int totalPrice(){
        return getPizzas().stream().mapToInt(Pizza::getPrice).sum();
    }

    @Override
    public String toString() {
        return "UserOrder{" +
            "user=" + user +
            ", pizzas=" + pizzas +
            '}';
    }
}
