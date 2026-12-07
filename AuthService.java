import java.io.IOException;
import java.util.List;

public final class AuthService {
    private AuthService() { }

    public static boolean register(String username, String password) throws IOException {
        if (username == null || password == null) return false;
        username = username.trim();
        if (username.isEmpty() || password.length() < 4 || username.contains("|")) return false;

        List<User> users = FileStore.loadUsers();
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) return false;
        }
        users.add(new User(username, password, "USER"));
        FileStore.saveUsers(users);
        return true;
    }

    public static User login(String username, String password) throws IOException {
        if (username == null || password == null) return null;
        for (User user : FileStore.loadUsers()) {
            if (user.getUsername().equalsIgnoreCase(username.trim())
                    && user.getPassword().equals(password)) return user;
        }
        return null;
    }
}
