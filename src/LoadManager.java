import javax.print.attribute.standard.Media;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

public class LoadManager {

    FileIO io = new FileIO();

    public void loadProfiles(User user, ArrayList<Media> media) {
        ArrayList<String> profile = io.readData("data/profiles/" + user.getUsername() + ".csv", true);

        for (String p : profile) {

            String[] s = p.split(";");
            String displayName = s[0];
            String bio = s[1];
            String imagePath = s[2];

            user.createProfile(displayName, bio, imagePath);
        }
    }

    public HashMap<String, User> loadUsers() {
        ArrayList<String> userData = io.readData("data/users/users.csv", true);
        HashMap<String,User> users = new HashMap<>();

        for (String s : userData) {
            String[] values = s.split(",");
            int id = Integer.parseInt(values[0].trim());
            String name = values[1].trim();
            String username = values[2].trim();
            String password = values[3].trim();
            String email = values[4].trim();
            int birthYear = Integer.parseInt(values[4].trim());

            User u = new User(id, name, username, password, email, birthYear);
            users.put(username, u);
        }
        return users;
    }
}