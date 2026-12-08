import java.util.ArrayList;

public class Event {
    private int ID;
    private Information information;
    private ArrayList<Organizer> organizers;
    private ArrayList<User> participants;
    private ArrayList<Comment> comments;

    public Event(int ID, Information information, ArrayList<Organizer> organizers) {

        if (information == null) {
            throw new IllegalArgumentException("Eventet skal have en beskrivelse");
        }

        if (organizers == null) {
            throw new IllegalArgumentException("Eventet skal have mindst en stiftet");
        }

        this.ID = ID;
        this.information = information;
        this.organizers = new ArrayList<>();
        this.participants = new ArrayList<>();
        this.comments = new ArrayList<>();
        this.organizers.add(organizers);
    }

    public boolean isFull() {
        return participants.size() >= information.getMaxParticipants();
    }

    public void addComment(Comment c) {
        if (c != null) {
            comments.add(c);
        }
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
        //V V V V V claude siger V V V V V return info; er ikke rigtigt åbenbart
        this.information = info;
    }

    /*
    remove og add participants (stod ikke i diagrammet)
    public boolean removeParticipant(User u) {
        return participants.remove(u);
    }

    public boolean addParticipant(User u) {
        if (isFull()) {
            return false;
        }
        participants.add(u);
        return true;
    }

    */

    //V V V V V claude hjalp med arraylist returns V V V V V

    public ArrayList<Organizer> getOrganizers() {
        return new ArrayList<>(organizers);
    }

    public ArrayList<User> getParticipants() {
        return new ArrayList<>(participants);
    }

    public ArrayList<Comment> getComments() {
        return new ArrayList<>(comments);
    }

    @Override
    public String toString() {
        return "Event ID" + ID + ": " + information + "\n" + "Tilmeldte: " + participants.size() + "/" + information.getMaxParticipants();
    }
}
