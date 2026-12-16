package guru.qa.view;

import guru.qa.model.User;
import guru.qa.model.UserOrder;

public interface MenuUi {

    UserOrder doOrder(User user);
}
