package utility;

import model.User;

import java.util.ArrayList;
import java.util.HashMap;

public class LoadManager {

    FileIO io = new FileIO();

    public HashMap<String, User> loadUsers() {
        ArrayList<String> userData = io.readData("data/users/users.csv", true);
        HashMap<String, User> users = new HashMap<>();

        if (userData == null) {
            return users;
        }

        for (String s : userData) {
            if (s == null || s.isBlank()) {
                continue; //skipper til næste String i loopet (springer tomme linjer over)
            }

            String[] values = s.split(";", -1);
            if (values.length < 9) {
                continue;
            }

            int id = Integer.parseInt(values[0].trim());
            String name = values[1];
            String username = values[2].trim();
            char[] password = values[3].toCharArray();
            String email = values[4].trim();
            int birthYear = Integer.parseInt(values[5].trim());
            String bio = values[6];
            String imagePath = values[7].trim();
            int[] eventIds = null;
            if (!values[8].isBlank()) {
                String[] idStrings = values[8].split(",");
                eventIds = new int[idStrings.length];
                for (int i = 0; i < idStrings.length; i++) {
                    eventIds[i] = Integer.parseInt(idStrings[i].trim());
                }
            }

            User u = new User(id, name, username, password, email, birthYear, bio, imagePath, eventIds);
            users.put(username, u);
        }
        return users;
    }

//    public model.Event convertStringToEvent(String s) {
//        String event = s;
//
//        return event;
//    }
}