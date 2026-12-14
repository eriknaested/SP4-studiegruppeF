package model;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Information {
    private String title;
    private String description;
    private String location;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private int maxParticipants;
    private ArrayList<String> categories;

    public Information(String title, String description, String location, LocalDateTime startTime, LocalDateTime endTime, int maxParticipants, ArrayList<String> categories) {
        this.title = title;
        this.description = description;
        this.location = location;
        this.startTime = startTime;
        this.endTime = endTime;
        this.maxParticipants = maxParticipants;
        this.categories = categories;
    }

    public boolean hasEnded() {
        //claude line 25
        return LocalDateTime.now().isAfter(endTime);
    }

    public String toString() {
        return title + " - " + description + " - " + location + " - " + startTime + " - " + endTime + " - max deltagere: " + maxParticipants;
    }


    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public int getMaxParticipants() {
        return maxParticipants;
    }

    public ArrayList<String> getCategories() {
        return categories;
    }

    public void addCategory(String name) {
        categories.add(name);
    }
}
