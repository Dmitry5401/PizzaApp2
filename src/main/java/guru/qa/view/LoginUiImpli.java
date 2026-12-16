package guru.qa.view;

import guru.qa.model.User;
import guru.qa.repository.UserRepository;

import java.util.Objects;
import java.util.Optional;

public class LoginUiImpli implements LoginUI{

    private final UserRepository userRepository;
    private final PizzaUi pizzaUi;

    public LoginUiImpli(UserRepository userRepository, PizzaUi pizzaUi) {
        this.userRepository = userRepository;
        this.pizzaUi = pizzaUi;
    }

    @Override
    public User doLogin() {
        String username = pizzaUi.askUsername();
        String password = pizzaUi.askPassword();

        Optional<User> userByName = userRepository.findByUsername(username);
        if (userByName.isEmpty() || !Objects.equals(userByName.get().getPassword(), password)) {
            pizzaUi.showError("Bad credentials :");
            throw new IllegalStateException("Authentification failed");
        } else {
            return userByName.get();
        }
    }
}
