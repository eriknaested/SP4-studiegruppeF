import java.util.Arrays;
import java.util.HashMap;

public class UserService {

    private HashMap<String, User> users;
    private LoadManager loadManager = new LoadManager();
    private SaveManager saveManager = new SaveManager();

    public UserService() {
        users = loadManager.loadUsers();
    }

    public boolean userLogin(String username, char[] password) {
        User savedUser = users.get(username);
        return savedUser != null && Arrays.equals(savedUser.getPassword(), password);  //getPassword() i User skal returnere en char[]
    }

    public boolean userRegister(int id, String name, String username, String password, String email, int birthYear) {
        User user = new User(id, name, username, password, email, birthYear);

        if (users.containsKey(username)) {
            return false; //Returnerer false, hvis username eksisterer
        } else {
            users.put(username, user);
            saveManager.saveUsers(users);
            return true;
        }
    }
}
