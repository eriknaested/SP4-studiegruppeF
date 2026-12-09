package service;

import model.User;
import utility.LoadManager;
import utility.SaveManager;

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
        return savedUser != null && Arrays.equals(savedUser.getPassword(), password);  //getPassword() i model.User skal returnere en char[]
    }

    public boolean userRegister(String name, String username, char[] password, String email, int birthYear) {
        if (users.containsKey(username)) {
            return false; //Returnerer false, hvis username eksisterer
        } else {
            User user = new User(name, username, password, email, birthYear, null, null, null);
            users.put(username, user);
            saveManager.saveUsers(users);
            return true;
        }
    }
}
