package guru.qa.repository;

import guru.qa.model.Pizza;

import java.util.List;
import java.util.Optional;

public interface MenuRepository {

    List<Pizza> allMenu();

    Optional<Pizza> findByName (String pizzaName);
}
