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

    User(String name, String username, char[] password, String email, int birthYear, String bio, String imagePath, int[] eventIds) {
        idCounter++;
        this.id = idCounter;
        this.name = name;
        this.username = username;
        this.password = password.clone();
        this.email = email;
        this.birthYear = birthYear;
        this.bio = bio;
        this.imagePath = imagePath;
        this.eventIds = eventIds;
    }

    public boolean checkPassword(char[] password) {
        return Arrays.equals(password, this.password);
    }

//    public void joinEvent(Event e) {
//
//    }


//    public leaveEvent (Event e) {
//
//    }

//    public ArrayList<Event> getEvents() {
//        return events;
//    }

    public char[] getPassword() {
        return password.clone();
    }

    public int getAge() {
        return LocalDate.now().getYear() - birthYear;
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

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public String toCSV() {
        StringBuilder stringEvents = new StringBuilder();
        for (int i : eventIds) {
            stringEvents.append(i).append(",");
        }
        return name + ";" + username + ";" + Arrays.toString(password) + ";" + email + ";" + birthYear + ";" +  bio + ";" + imagePath + ";" + stringEvents;
    }
}
