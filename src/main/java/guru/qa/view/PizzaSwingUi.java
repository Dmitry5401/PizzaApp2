package guru.qa.view;

import guru.qa.model.Pizza;
import guru.qa.model.UserOrder;

import javax.swing.*;
import java.util.List;

public class PizzaSwingUi implements PizzaUi {
    @Override
    public String askUsername() {
        return JOptionPane.showInputDialog("Username:");
    }

    @Override
    public String askPassword() {
        return JOptionPane.showInputDialog("Password:");
    }

    @Override
    public void showError(String message) {
        JOptionPane.showInternalMessageDialog(
            null,
            message,
            "ERROR",
            JOptionPane.ERROR_MESSAGE
        );
    }

    @Override
    public void printMenu(List<Pizza> menu) {
        JOptionPane.showInternalMessageDialog(
            null,
            menu,
            "MENU",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    @Override
    public String pickPizza() {
        return JOptionPane.showInputDialog("Pick pizza from menu: ");
    }

    @Override
    public boolean isContinue() {
        return JOptionPane.showConfirmDialog(
            null,
            "Would you like to continue: y/n",
            "Continue?",
            JOptionPane.YES_NO_OPTION
        ) == 0;
    }

    @Override
    public void printOrderPrice(int orderPrice) {
        JOptionPane.showInternalMessageDialog(
            null,
            orderPrice,
            "Order Price",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    @Override
    public void printOrders(List<UserOrder> orders) {
        JOptionPane.showInternalMessageDialog(
            null,
            orders,
            "Orders",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}
