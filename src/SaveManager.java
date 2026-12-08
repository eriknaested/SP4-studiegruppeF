import java.util.ArrayList;
import java.util.HashMap;

public class SaveManager {

    FileIO io = new FileIO();

    public void saveUsers(HashMap<String, User> users) {
        ArrayList<String> usersData = new ArrayList<>();

        for (User u : users) {
            usersData.add(u.toCSV());
        }

        io.saveData(usersData, "data/users/users.csv", "Name, Username, Password, Email, BirthYear");

        System.out.println(("Users saved to csv"));
    }


}