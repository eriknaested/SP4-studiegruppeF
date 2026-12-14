package model;

import java.time.LocalDate;
import java.util.Arrays;

public class User {

    private int id;
    private String name;
    private String username;
    private char[] password;
    private String email;
    private int birthYear;
    private String bio;
    private String imagePath;
    private int[] eventIds;
    private static int idCounter = 0;

    //constructor til nye brugere, ID tælles op
    public User(String name, String username, char[] password, String email, int birthYear, String bio, String imagePath, int[] eventIds) {
        this(idCounter, name, username, password, email, birthYear, bio, imagePath, eventIds);
    }

    //constructor til at loade eksisterende brugere
    public User(int id, String name, String username, char[] password, String email, int birthYear, String bio, String imagePath, int[] eventIds) {

        this.id = id;
        this.name = name;
        this.username = username;
        this.password = password.clone();
        this.email = email;
        this.birthYear = birthYear;
        this.bio = bio;
        this.imagePath = imagePath;
        if (eventIds != null) {
            this.eventIds = eventIds;
        } else {
            this.eventIds = new int[0];
        }

        if (id >= idCounter) {
            idCounter = id + 1;
        }
    }

    public boolean checkPassword(char[] password) {
        return Arrays.equals(password, this.password);
    }

//    public void joinEvent(model.Event e) {
//
//    }


//    public leaveEvent (model.Event e) {
//
//    }

//    public ArrayList<model.Event> getEvents() {
//        return events;
//    }

    public int[] getEventIds() {
        return eventIds;
    }

    public char[] getPassword() {
        return password.clone();
    }

    public int getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(int birthYear) {
        this.birthYear = birthYear;
    }

    public int getAge() {
        return LocalDate.now().getYear() - birthYear;
    }

    public void setAge(int age) {
        birthYear = LocalDate.now().getYear() - birthYear;
    }

    @Override
    public String toString() {
        return username + " (" + getAge() + ")";
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getBio() {
        return bio;
    }

    public String getName() {
        return name;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String toCSV() {
        String events = "";

        if (eventIds != null) {
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < eventIds.length; i++) {
                stringBuilder.append(eventIds[i]);

                if (i < eventIds.length - 1) {
                    stringBuilder.append(",");
                }
            }
            events = stringBuilder.toString();
        }

        String bioText = "";
        if (bio != null) {
            bioText = bio;
        }

        String imagePathText = "";
        if (imagePath != null) {
            imagePathText = imagePath;
        }
        return id + ";" + name + ";" + username + ";" + new String(password) + ";" + email + ";" + birthYear + ";" +  bioText + ";" + imagePathText + ";" + events;
    }

    public void joinEvent(Event event) {
        event.getParticipants().add(this);
    }

    public void leaveEvent(Event event) {
        event.getParticipants().remove(this);
    }

    public void setEmail(String email) {
        this.email = email;
    }

}
