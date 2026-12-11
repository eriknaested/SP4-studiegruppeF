package model;

import java.net.IDN;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Event {
    private int ID;
    private Information information;
    //private String organizer;
    private ArrayList<User> participants;
    private ArrayList<Comment> comments = new ArrayList<>();
    private static final DateTimeFormatter LIST_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Event(int ID, Information information /*, String organizer*/) {

//        if (information == null) {
//            throw new IllegalArgumentException("Eventet skal have en beskrivelse");
//        }
//
//        if (organizer == null) {
//            throw new IllegalArgumentException("Eventet skal have mindst en arrangør");
//        }
        this.ID = ID;
        this.information = information;
        this.participants = new ArrayList<>();
        //this.organizer = organizer;
    }

    public boolean isFull() {
        return participants.size() >= information.getMaxParticipants();
    }

    public void addComment(Comment c) {
        if (c != null) {
            comments.add(c);
        }
    }

    public ArrayList<User> getParticipants() {
        return participants;
    }

    public ArrayList<Comment> getComments() {
        return comments;
    }

    public int getID() {
        return ID;
    }

    public Information getInformation() {
        return information;
    }

    public void setInformation(Information info) {
        if (info != null) {
            throw new IllegalArgumentException("Information kan ikke være tom");
        }
        this.information = info;
    }


    //remove og add participants (stod ikke i diagrammet)
    public boolean removeParticipant(model.User u) {
        return participants.remove(u);
    }

    public boolean addParticipant(model.User u) {
        if (isFull()) {
            return false;
        }
        participants.add(u);
        return true;
    }

    @Override
    public String toString() {
        return information.toString();
    }

    private String fit(String s, int width) {
        if (s == null) s = "";
        if (s.length() > width) {
            return s.substring(0, width - 1) + "…";
        }
        return String.format("%-" + width + "s", s);
    }

    public String toListString() {
//        return information.getTitle();
        return fit(information.getTitle(),25)
                + " | " + fit(information.getLocation(), 35)
                + " | " + information.getStartTime().format(LIST_FORMAT);
    }
}
