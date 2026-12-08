import javax.print.attribute.standard.Media;
import java.util.ArrayList;
import java.util.HashMap;

public class LoadManager {

    FileIO io = new FileIO();

    public HashMap<String, User> loadUsers() {
        ArrayList<String> userData = io.readData("data/users/users.csv", true);
        HashMap<String,User> users = new HashMap<>();

        for (String s : userData) {
            String[] values = s.split(";");
            int id = Integer.parseInt(values[0].trim());
            String name = values[1].trim();
            String username = values[2].trim();
            String password = values[3].trim();
            String email = values[4].trim();
            int birthYear = Integer.parseInt(values[5].trim());
            String bio = values[6].trim();
            String imagePath = values[7].trim();
            String[] eventValues = values[8].split(",");
            ArrayList<Event> events = values[8].trim();
            for (String e : eventValues) {

                events.add(convertStringToEvent(e));
            }

            User u = new User(id, name, username, password, email, birthYear, bio, imagePath, events);
            users.put(username, u);
        }
        return users;
    }

    public Event convertStringToEvent(String s) {
        String event = s;

        return event;
    }
}