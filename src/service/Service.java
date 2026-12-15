package service;

import db.DBManager;
import model.Comment;
import model.Event;
import model.User;
import utility.FileIO;
import utility.LoadManager;
import utility.SaveManager;

import java.time.LocalDateTime;
import java.util.*;

public class Service {

    private HashMap<String, User> users;
    private User currentUser;
    private User viewedUser;
    private ArrayList<Event> events;

    private DBManager dbManager;
    private LoadManager loadManager;
    private SaveManager saveManager;
    private Event selectedEvent;

    // Constructor
    public Service() {
        this.events = new ArrayList<>();
        this.currentUser = null;
        this.viewedUser = null;

        this.dbManager = new DBManager();
        this.loadManager = new LoadManager();
        this.saveManager = new SaveManager();

        startSession();
    }

    // Starts the application session
    public void startSession() {
        dbManager.connect("jdbc:sqlite:/Users/eriknaested/IdeaProjects/SP4-studiegruppeF/src/db/events (1) (2).db");
        loadData();
    }

    // Ends the application session
    public void endSession() {
        setCurrentUser(null);
        loadData(); //loads data again
        //dbManager.close();
    }

    // Loads data from database
    private void loadData() {
        users = loadManager.loadUsers();
        events = dbManager.loadEvents(users.values());
    }

    // Returns the currently logged-in user
    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;
    }

    // Updates a user's profile
    public void updateUser(String username, String email, int birthYear, String bio) {

        currentUser.setUsername(username);
        currentUser.setEmail(email);
        currentUser.setBirthYear(birthYear);
        currentUser.setBio(bio);

        saveManager.saveUsers(users);
    }

    // Returns all users
    public HashMap<String, User> getUsers() {
        return users;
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

        boolean isAttending = false;
        for (int id : user.getEventIds()) {
            if (id == event.getID()) {
                isAttending = true;
                break;
            }
        }

        if (isAttending) {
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

    // Returns events for a specific user
    public ArrayList<Event> getEventsForUser(User user) {
        ArrayList<Event> result = new ArrayList<>();

        for (Event event : events) {
            for (User participant : event.getParticipants()) {
                if (participant.getId() == user.getId()) {
                    result.add(event);
                    break;
                }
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

    // Exports events to a file
    public void exportEvents(String path) {

        ArrayList<String> data = new ArrayList<>();

        for (Event event : events) {
            data.add(event.toString());
        }

        FileIO fileIO = new FileIO();
        fileIO.saveData(data, path, "Events");
    }

    public boolean userLogin(String username, char[] password) {
        User savedUser = users.get(username);

        if (savedUser == null || !Arrays.equals(savedUser.getPassword(), password)) {
            return false;
        }

        setCurrentUser(savedUser);

        return true;
    }

    public boolean userRegister(String name, String username, char[] password, String email, int birthYear) {
        if (users.containsKey(username)) {
            return false; //Returnerer false, hvis username eksisterer
        } else {
            User user = new User(name, username, password, email, birthYear, null, "UI-images/default.jpg", null);
            users.put(username, user);
            saveManager.saveUsers(users);
            return true;
        }
    }

    public void setSelectedEvent(Event selectedEvent) {
        this.selectedEvent = selectedEvent;
    }

    public Event getSelectedEvent() {
        return selectedEvent;
    }

    public User getViewedUser() {
        return viewedUser;
    }

    public void setViewedUser(User viewedUser) {
        this.viewedUser = viewedUser;
    }
}