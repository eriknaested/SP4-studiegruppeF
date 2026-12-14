package utility;

import gui.*;
import model.Event;
import service.Service;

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

    public void registerScreens(Service service) {
        register("start", new StartScreen(this, service));
        register("main", new MainScreen(this, service));
        register("log in", new LogInScreen(this, service));
        register("register", new RegisterUserScreen(this, service));
        register("view events", new EventScreen(this, service));
        register("view user", new EditUserScreen(this, service));
        register("event details", new EventDetailedScreen(this, service));

    }
}
