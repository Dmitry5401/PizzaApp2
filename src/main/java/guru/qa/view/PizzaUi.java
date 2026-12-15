package guru.qa.view;

import guru.qa.model.Pizza;
import guru.qa.model.UserOrder;

import java.util.List;

public interface PizzaUi {

    String askUsername();

    String askPassword();

    void showError(String message);

    void printMenu(List<Pizza> menu);

    String askPickPizza();

    boolean isContinue();

    void printOrderPrice(int orderPrice);

    void printOrders(List<UserOrder> orders);

}
