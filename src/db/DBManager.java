package db;

import model.Comment;
import model.Event;
import model.Information;
import model.User;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;


public class DBManager {

    private Connection conn;

    // Datoer gemmes som tekst i formatet 2027-01-12T10:00:00 som set i db'em
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ISO_LOCAL_DATE_TIME;



    public void connect(String url) {
        try {
            conn = DriverManager.getConnection(url);

            Statement stmt = conn.createStatement();
            stmt.execute("PRAGMA foreign_keys = ON");

            createTables();
            System.out.println("connection succesful");
        } catch (SQLException e) {
            System.out.println("Not possible to connect to database: " + e.getMessage());
        }
    }

    public void close() {
        try {
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException e) {
            System.out.println("Could not close database: " + e.getMessage());
        }
    }


    private void createTables() {
        try {
            Statement stmt = conn.createStatement();

            String sql = "CREATE TABLE IF NOT EXISTS events ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "title TEXT NOT NULL, "
                    + "description TEXT, "
                    + "location TEXT NOT NULL, "
                    + "start_time TEXT NOT NULL, "
                    + "end_time TEXT NOT NULL, "
                    + "max_participants INTEGER NOT NULL CHECK (max_participants > 0), "
                    + "CHECK (end_time > start_time))";
            stmt.execute(sql);

            sql = "CREATE TABLE IF NOT EXISTS categories ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "name TEXT NOT NULL UNIQUE)";
            stmt.execute(sql);

            sql = "CREATE TABLE IF NOT EXISTS event_categories ("
                    + "event_id INTEGER NOT NULL REFERENCES events(id) ON DELETE CASCADE, "
                    + "category_id INTEGER NOT NULL REFERENCES categories(id) ON DELETE CASCADE, "
                    + "PRIMARY KEY (event_id, category_id))";
            stmt.execute(sql);

            sql = "CREATE TABLE IF NOT EXISTS event_participants ("
                    + "user_id INTEGER NOT NULL, "
                    + "event_id INTEGER NOT NULL REFERENCES events(id) ON DELETE CASCADE, "
                    + "joined_at TEXT NOT NULL DEFAULT (strftime('%Y-%m-%dT%H:%M:%S', 'now')), "
                    + "PRIMARY KEY (user_id, event_id))";
            stmt.execute(sql);

            sql = "CREATE TABLE IF NOT EXISTS comments ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "event_id INTEGER NOT NULL REFERENCES events(id) ON DELETE CASCADE, "
                    + "user_id INTEGER NOT NULL, "
                    + "text TEXT NOT NULL, "
                    + "created_at TEXT NOT NULL DEFAULT (strftime('%Y-%m-%dT%H:%M:%S', 'now')))";
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Could not create tables: " + e.getMessage());
        }
    }

    public void runScript(String path) {
        try {
            String script = "";
            for (String line : Files.readAllLines(Paths.get(path))) {
                if (!line.trim().startsWith("--")) {
                    script = script + line + "\n";
                }
            }

            Statement stmt = conn.createStatement();
            for (String sql : script.split(";")) {
                if (!sql.trim().isEmpty()) {
                    stmt.execute(sql);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read file " + path + ": " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Could not run script: " + e.getMessage());
        }
    }

    // Fylder testdata i, men kun hvis der ingen events er endnu
    public void seedIfEmpty(String seedPath) {
        String sql = "SELECT COUNT(*) FROM events";
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            int antal = rs.getInt(1);
            rs.close();

            if (antal == 0) {
                runScript(seedPath);
            }
        } catch (SQLException e) {
            System.out.println("Could not check events: " + e.getMessage());
        }
    }


    // Henter alle events med kategorier, deltagere og kommentarer
    public ArrayList<Event> loadEvents(ArrayList<User> users) {
        ArrayList<Event> data = new ArrayList<>();
        String sql = "SELECT id, title, description, location, start_time, end_time, max_participants "
                + "FROM events ORDER BY start_time";
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Information info = new Information(
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("location"),
                        LocalDateTime.parse(rs.getString("start_time")),
                        LocalDateTime.parse(rs.getString("end_time")),
                        rs.getInt("max_participants"));
                data.add(new Event(rs.getInt("id"), info));
            }
            rs.close();

            // Når listen af events er hentet, fyldes resten ud
            for (Event e : data) {
                loadCategories(e);
                loadParticipants(e, users);
                loadComments(e, users);
            }
        } catch (SQLException e) {
            System.out.println("Could not load events: " + e.getMessage());
        }
        return data;
    }

    // Returnerer null, hvis eventet ikke findes
    public Event loadEvent(int eventID, ArrayList<User> users) {
        for (Event e : loadEvents(users)) {
            if (e.getID() == eventID) {
                return e;
            }
        }
        return null;
    }

    // "Mine events": de events brugeren er tilmeldt
    public ArrayList<Event> loadEventsForUser(int userID, ArrayList<User> users) {
        ArrayList<Event> data = new ArrayList<>();

        for (Event e : loadEvents(users)) {
            for (User u : e.getParticipants()) {
                if (u.getId() == userID) {
                    data.add(e);
                }
            }
        }
        return data;
    }

    // Alle kategorier, fx til et filter i GUI'en
    public ArrayList<String> loadCategoryNames() {
        ArrayList<String> data = new ArrayList<>();
        String sql = "SELECT name FROM categories ORDER BY name";
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                data.add(rs.getString("name"));
            }
            rs.close();
        } catch (SQLException e) {
            System.out.println("Could not load categories: " + e.getMessage());
        }
        return data;
    }

    private void loadCategories(Event e) throws SQLException {
        String sql = "SELECT c.name FROM categories c "
                + "JOIN event_categories ec ON ec.category_id = c.id "
                + "WHERE ec.event_id = ? ORDER BY c.name";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, e.getID());
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            e.getInformation().addCategory(rs.getString("name"));
        }
        rs.close();
    }

    private void loadParticipants(Event e, ArrayList<User> users) throws SQLException {
        String sql = "SELECT user_id FROM event_participants WHERE event_id = ? ORDER BY joined_at";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, e.getID());
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            User u = findUser(users, rs.getInt("user_id"));
            if (u != null) {
                e.getParticipants().add(u);
            }
        }
        rs.close();
    }

    private void loadComments(Event e, ArrayList<User> users) throws SQLException {
        String sql = "SELECT id, user_id, text, created_at FROM comments "
                + "WHERE event_id = ? ORDER BY created_at, id";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, e.getID());
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            User author = findUser(users, rs.getInt("user_id"));
            if (author != null) {
                LocalDateTime createdAt = LocalDateTime.parse(rs.getString("created_at"));
                e.addComment(new Comment(rs.getInt("id"), rs.getString("text"), author, createdAt));
            }
        }
        rs.close();
    }

    // Finder brugeren med et bestemt id i listen (null, hvis den ikke findes)
    private User findUser(ArrayList<User> users, int id) {
        for (User u : users) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;
    }


    // Gemmer et nyt event og returnerer det id, det fik i databasen (-1 hvis det gik galt)
    public int saveEvent(Information info) {
        String sql = "INSERT INTO events (title, description, location, start_time, end_time, max_participants) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, info.getTitle());
            ps.setString(2, info.getDescription());
            ps.setString(3, info.getLocation());
            ps.setString(4, info.getStartTime().format(FORMAT));
            ps.setString(5, info.getEndTime().format(FORMAT));
            ps.setInt(6, info.getMaxParticipants());
            ps.executeUpdate();

            int eventID = lastInsertedID();
            saveCategories(eventID, info.getCategories());
            return eventID;
        } catch (SQLException e) {
            System.out.println("Could not save event: " + e.getMessage());
            return -1;
        }
    }

    public void updateEvent(Event e) {
        Information info = e.getInformation();
        String sql = "UPDATE events SET title = ?, description = ?, location = ?, "
                + "start_time = ?, end_time = ?, max_participants = ? WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, info.getTitle());
            ps.setString(2, info.getDescription());
            ps.setString(3, info.getLocation());
            ps.setString(4, info.getStartTime().format(FORMAT));
            ps.setString(5, info.getEndTime().format(FORMAT));
            ps.setInt(6, info.getMaxParticipants());
            ps.setInt(7, e.getID());
            ps.executeUpdate();

            // Kategorierne slettes og gemmes igen
            sql = "DELETE FROM event_categories WHERE event_id = ?";
            PreparedStatement delete = conn.prepareStatement(sql);
            delete.setInt(1, e.getID());
            delete.executeUpdate();
            saveCategories(e.getID(), info.getCategories());
        } catch (SQLException ex) {
            System.out.println("Could not update event: " + ex.getMessage());
        }
    }

    // Tilmeldinger, kommentarer og kategorikoblinger slettes automatisk med CASCADE
    public void deleteEvent(int eventID) {
        String sql = "DELETE FROM events WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, eventID);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Could not delete event: " + e.getMessage());
        }
    }

    // Kobler eventet til kategorier, der allerede findes i categories-tabellen de kommer fra seed.sql
    private void saveCategories(int eventID, ArrayList<String> categories) throws SQLException {
        String sql = "INSERT INTO event_categories (event_id, category_id) "
                + "SELECT ?, id FROM categories WHERE name = ?";
        for (String name : categories) {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, eventID);
            ps.setString(2, name);
            ps.executeUpdate();
        }
    }

    // Det id, databasen lige har givet den sidst indsatte række
    private int lastInsertedID() throws SQLException {
        String sql = "SELECT last_insert_rowid()";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        int id = rs.getInt(1);
        rs.close();
        return id;
    }

    public void saveParticipant(int userID, int eventID) {
        String sql = "INSERT INTO event_participants (user_id, event_id) VALUES (?, ?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userID);
            ps.setInt(2, eventID);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Could not sign up user: " + e.getMessage());
        }
    }

    public void deleteParticipant(int userID, int eventID) {
        String sql = "DELETE FROM event_participants WHERE user_id = ? AND event_id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userID);
            ps.setInt(2, eventID);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Could not remove user from event: " + e.getMessage());
        }
    }

    public int countParticipants(int eventID) {
        String sql = "SELECT COUNT(*) FROM event_participants WHERE event_id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, eventID);
            ResultSet rs = ps.executeQuery();
            int antal = rs.getInt(1);
            rs.close();
            return antal;
        } catch (SQLException e) {
            System.out.println("Could not count participants: " + e.getMessage());
            return 0;
        }
    }


    // Gemmer en kommentar og returnerer det id, den fik i databasen
    public int saveComment(Comment c, int eventID) {
        String sql = "INSERT INTO comments (event_id, user_id, text, created_at) VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, eventID);
            ps.setInt(2, c.getAuthor().getId());
            ps.setString(3, c.getText());
            ps.setString(4, c.getCreatedAt().format(FORMAT));
            ps.executeUpdate();

            return lastInsertedID();
        } catch (SQLException e) {
            System.out.println("Could not save comment: " + e.getMessage());
            return -1;
        }
    }

    public void deleteComment(int commentID) {
        String sql = "DELETE FROM comments WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, commentID);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Could not delete comment: " + e.getMessage());
        }
    }
}