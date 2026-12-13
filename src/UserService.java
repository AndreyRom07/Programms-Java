import java.util.ArrayList;
import java.util.List;

public class UserService {
    private final List<User> users;
    private final FileStorage storage;

    public UserService() {
        this.storage = FileStorage.getInstance();
        this.users = storage.loadUsers();
    }

    public List<User> getAllUsers() {
        return users;
    }

    public boolean isLoginUnique(String login) {
        for (User user : users) {
            if (user.getLogin().equals(login)) {
                return false;
            }
        }
        return true;
    }

    public User authentication(String login, String password) {
        for (User user : users) {
            if (user.getLogin().equals(login) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    public void addUser(User user) {
        users.add(user);
        storage.saveUsers(users);
    }

    public void saveUser() {
        storage.saveUsers(users);
    }

    public void deleteUser(User user) {
        users.remove(user);
        storage.saveUsers(users);
    }

    public List<User> getUserRole(int role) {
        List<User> result = new ArrayList<>();
        for (User user : users) {
            if (user.getRole() == User.ROLE_USER) {
                result.add(user);
            }
        }
        return result;
    }
}