
import java.util.ArrayList;

public class Service {

    private String name;
    private ArrayList<User> users;
    private User currentUser;
    private ArrayList<Event> events;

    private DBManager dbManager;

    // Constructor
    public Service(String name) {
        this.name = name;
        this.users = new ArrayList<>();
        this.events = new ArrayList<>();
        this.currentUser = null;

        this.dbManager = new DBManager("jdbc:sqlite:database.db");

        startSession();
    }

    // Starts the application session
    public void startSession() {
        dbManager.connect();
        loadData();
    }

    // Ends the application session
    public void endSession() {
        dbManager.close();
    }

    // Loads data from database
    private void loadData() {
        users = dbManager.loadUsers();
        events = dbManager.loadEvents();
    }

    // Registers a new user
    public User registerUser(String username, String password,
                             String email, int birthYear) {

        if (isUsernameTaken(username)) {
            return null;
        }

        int newID = users.size() + 1;

        User user = new User(newID, username, password, email, birthYear);

        users.add(user);
        dbManager.saveUser(user);

        return user;
    }

    // Logs in a user
    public boolean login(String username, String password) {

        for (User user : users) {

            if (user.getUsername().equals(username)
                    && user.checkPassword(password)) {

                currentUser = user;
                return true;
            }
        }

        return false;
    }

    // Logs out the current user
    public void logout() {
        currentUser = null;
    }

    // Returns the currently logged-in user
    public User getCurrentUser() {
        return currentUser;
    }

    // Updates a user's profile
    public void updateProfile(User user, String displayName, String bio) {

        Profile profile = user.getProfile();

        profile.setDisplayName(displayName);
        profile.setBio(bio);

        dbManager.updateUser(user);
    }

    // Returns all users
    public ArrayList<User> getUsers() {
        return users;
    }

    // Checks whether a username already exists
    private boolean isUsernameTaken(String username) {

        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                return true;
            }
        }

        return false;
    }

    // Finds an event by ID
    public Event getEvent(int eventID) {

        for (Event event : events) {
            if (event.getID() == eventID) {
                return event;
            }
        }

        return null;
    }

    // Returns all events
    public ArrayList<Event> getEvents() {
        return events;
    }

    // Searches events by keyword
    public ArrayList<Event> searchEvents(String keyword) {

        ArrayList<Event> results = new ArrayList<>();

        for (Event event : events) {

            if (event.getInformation().getTitle()
                    .toLowerCase().contains(keyword.toLowerCase())) {

                results.add(event);
            }
        }

        return results;
    }

    // Joins an event
    public boolean joinEvent(User user, Event event) {

        if (event == null || user == null || event.isFull()) {
            return false;
        }

        if (user.getEvents().contains(event)) {
            return false;
        }

        user.joinEvent(event);
        dbManager.saveParticipant(user.getID(), event.getID());

        return true;
    }

    // Leaves an event
    public void leaveEvent(User user, Event event) {

        if (user != null && event != null) {
            user.leaveEvent(event);
            dbManager.deleteParticipant(user.getID(), event.getID());
        }
    }

    // Returns events for a specific user
    public ArrayList<Event> getEventsForUser(User user) {

        ArrayList<Event> result = new ArrayList<>();

        for (Event event : events) {
            if (user.getEvents().contains(event)) {
                result.add(event);
            }
        }

        return result;
    }

    // Exports events to a file
    public void exportEvents(String path) {

        ArrayList<String> data = new ArrayList<>();

        for (Event event : events) {
            data.add(event.toString());
        }

        FileIO fileIO = new FileIO();
        fileIO.saveData(data, path, "Events");
    }
}