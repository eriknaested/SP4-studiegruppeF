import java.util.ArrayList;
import java.util.HashMap;

public class SaveManager {

    FileIO io = new FileIO();

    public void saveUsers(HashMap<String, User> users) {
        ArrayList<String> usersData = new ArrayList<>();

        for (User u : users.values()) {
            usersData.add(u.toCSV());
        }

        io.saveData(usersData, "data/users/users.csv", "name, username, password, email,birthYear, bio, imagePath, events");

        System.out.println(("Brugere gemt i csv"));
    }
}