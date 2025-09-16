package app;

import application.UserController;
import domain.User;
import infrastructure.MySqlUserRepository;
import infrastructure.SmtpEmailServices;

public class MainUserApp {
    public static void main(String[] args) {
        var repo = new MySqlUserRepository();
        var email = new SmtpEmailServices();
        var controller = new UserController(repo, email);

        User u = new User("alice@example");
        controller.register(u);
    }
}
