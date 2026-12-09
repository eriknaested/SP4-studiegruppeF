package model;

import java.util.ArrayList;

public class Event {
    private static int idCounter = 0;
    private int ID;
    private String title;
    private Information information;
    private String organizer;
    private ArrayList<User> participants;
//    private ArrayList<Comment> comments;

    public Event(String title, Information information, String organizer) {

        if (information == null) {
            throw new IllegalArgumentException("Eventet skal have en beskrivelse");
        }

        if (organizer == null) {
            throw new IllegalArgumentException("Eventet skal have mindst en arrangør");
        }
        this.title = title;
        idCounter++;
        this.ID = idCounter;
        this.information = information;
        this.organizer = organizer;
        this.participants = new ArrayList<>();
        //this.comments = new ArrayList<>();
    }

    public boolean isFull() {
        return participants.size() >= information.getMaxParticipants();
    }

//    public void addComment(Comment c) {
//        if (c != null) {
//            comments.add(c);
//        }
//    }

    public int getID() {
        return ID;
    }

    public Information getInformation() {
        return information;
    }

    public void setInformation(Information info) {
        if (info != null) {
            throw new IllegalArgumentException("model.Information kan ikke være tom");
        }
        //V V V V V claude siger V V V V V return info; er ikke rigtigt åbenbart
        this.information = info;
    }

    /*
    remove og add participants (stod ikke i diagrammet)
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

    */

    //V V V V V claude hjalp med arraylist returns V V V V V


    public String getOrganizer() {
        return organizer;
    }

    public ArrayList<User> getParticipants() {
        return new ArrayList<>(participants);
    }

//    public ArrayList<Comment> getComments() {
//        return new ArrayList<>(comments);
//    }

    @Override
    public String toString() {
        return "model.Event ID" + ID + ": " + information + "\n" + "Tilmeldte: " + participants.size() + "/" + information.getMaxParticipants();
    }
}
