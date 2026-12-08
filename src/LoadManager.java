import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class LoadManager {

    FileIO io = new FileIO();

    public HashMap<String, User> loadUsers() {
        ArrayList<String> userData = io.readData("data/users/users.csv", true);
        HashMap<String,User> users = new HashMap<>();

        for (String s : userData) {
            String[] values = s.split(";");
            int id = Integer.parseInt(values[0].trim());
            String name = values[1];
            String username = values[2].trim();
            char[] password = values[3].toCharArray();
            String email = values[4].trim();
            int birthYear = Integer.parseInt(values[5].trim());
            String bio = values[6];
            String imagePath = values[7].trim();
            int[] eventIds = Arrays.stream(values[8].split(","))
                    .map(String::trim)
                    .mapToInt(Integer::parseInt)
                    .toArray();

            User u = new User(name, username, password, email, birthYear, bio, imagePath, eventIds);
            users.put(username, u);
        }
        return users;
    }

//    public Event convertStringToEvent(String s) {
//        String event = s;
//
//        return event;
//    }
}