package guru.qa.repository;

import guru.qa.model.User;
import guru.qa.model.UserOrder;

import java.util.List;
import java.util.Optional;

public interface OrderRepository {

    Optional<List<UserOrder>> findOrdersByUser(User user);

    void saveOrder(UserOrder order);
}
