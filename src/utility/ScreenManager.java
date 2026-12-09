package utility;

import gui.*;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class ScreenManager {

    private final JFrame frame;
    private final Map<String, GUI> screens = new HashMap<>();

    public ScreenManager(JFrame frame) {
        this.frame = frame;
    }

    public void register(String name, GUI screen) {
        screens.put(name, screen);
    }

    public void show(String name) {
        GUI screen = screens.get(name);
        frame.setContentPane(screen.build());
        screen.onShow();
        frame.revalidate();
        frame.repaint();
    }

    public void registerScreens() {
        register("start", new StartScreen(this));
        register("main", new MainScreen(this));
        register("log in", new LogInScreen(this));
        register("register", new RegisterUserScreen(this));
        register("view events", new ViewEventsScreen(this));
        register("view user", new ViewUserScreen(this));
    }

}
