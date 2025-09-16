package infrastructure;

import domain.User;
import domain.UserRepository;

public class MySqlUserRepository implements UserRepository {
    public void save(User u){
        System.out.println("Saving user " + u.getEmail() + " to MySQL ");
    }
}
