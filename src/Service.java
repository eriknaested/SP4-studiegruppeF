import db.DBManager;
import model.Comment;
import model.Event;
import model.Information;
import model.User;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;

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

        this.dbManager = new DBManager();

        startSession();
    }

    // Starts the application session
    public void startSession() {
        dbManager.connect("jdbc:sqlite:events.db");
        dbManager.seedIfEmpty("db/seed.sql");
        loadData();
    }

    // Ends the application session
    public void endSession() {
        dbManager.close();
    }

    // Loads users from users.csv, events from the database
    private void loadData() {
        events = dbManager.loadEvents(users);
    }

    // Registers a new user
    public User registerUser(String name, String username, char[] password,
                             String email, int birthYear) {

        if (isUsernameTaken(username)) {
            return null;
        }

        // id'et tælles op af User selv
        User user = new User(name, username, password, email, birthYear, "", "", null);

        users.add(user);

        return user;
    }

    // Logs in a user
    public boolean login(String username, char[] password) {

        for (User user : users) {

            if (user.getUsername().equals(username)
                    && user.checkPassword(Arrays.toString(password))) {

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
    public void updateProfile(User user, String bio, String imagePath) {

        user.setBio(bio);
        user.setImagePath(imagePath);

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

    // Searches events by keyword (title, description and location)
    public ArrayList<Event> searchEvents(String keyword) {

        ArrayList<Event> results = new ArrayList<>();
        String word = keyword.toLowerCase();

        for (Event event : events) {
            Information info = event.getInformation();

            if (info.getTitle().toLowerCase().contains(word)
                    || info.getDescription().toLowerCase().contains(word)
                    || info.getLocation().toLowerCase().contains(word)) {

                results.add(event);
            }
        }

        return results;
    }

    // Returns events in a category, e.g. "Hobby"
    public ArrayList<Event> getEventsInCategory(String category) {

        ArrayList<Event> results = new ArrayList<>();

        for (Event event : events) {
            if (event.getInformation().getCategories().contains(category)) {
                results.add(event);
            }
        }

        return results;
    }

    // Creates a new event. Returns null if the information is not valid.
    public Event createEvent(Information info) {

        if (info.getEndTime().isBefore(info.getStartTime())
                || info.getEndTime().equals(info.getStartTime())
                || info.getMaxParticipants() < 1) {
            return null;
        }

        int newID = dbManager.saveEvent(info);

        if (newID == -1) {
            return null;
        }

        Event event = new Event(newID, info);
        events.add(event);

        return event;
    }

    // Joins an event
    public boolean joinEvent(User user, Event event) {

        if (event == null || user == null || event.isFull()) {
            return false;
        }

        if (event.getParticipants().contains(user)) {
            return false;
        }

        user.joinEvent(event);
        dbManager.saveParticipant(user.getId(), event.getID());

        return true;
    }

    // Leaves an event
    public void leaveEvent(User user, Event event) {

        if (user != null && event != null) {
            user.leaveEvent(event);
            dbManager.deleteParticipant(user.getId(), event.getID());
        }
    }

    // Returns events for a specific user ("Mine events")
    public ArrayList<Event> getEventsForUser(User user) {

        ArrayList<Event> result = new ArrayList<>();

        for (Event event : events) {
            if (event.getParticipants().contains(user)) {
                result.add(event);
            }
        }

        return result;
    }

    // Adds a comment to an event
    public Comment addComment(User user, Event event, String text) {

        if (user == null || event == null || text == null || text.trim().isEmpty()) {
            return null;
        }

        LocalDateTime now = LocalDateTime.now();
        int commentID = dbManager.saveComment(new Comment(0, text, user, now), event.getID());

        if (commentID == -1) {
            return null;
        }

        Comment comment = new Comment(commentID, text, user, now);
        event.addComment(comment);

        return comment;
    }

    // Deletes a comment
    public void deleteComment(Event event, Comment comment) {

        if (currentUser != null && comment.getAuthor().getId() == currentUser.getId()) {
            dbManager.deleteComment(comment.getID());
            event.getComments().remove(comment);
        }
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