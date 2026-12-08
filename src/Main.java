import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        JFrame frame = new JFrame("PensionistHub");
        ImageIcon icon = new ImageIcon("UI-images/logo.png");
        frame.setIconImage(icon.getImage());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1280, 720);
        frame.setResizable(false);

        ScreenManager screens = new ScreenManager(frame);

        screens.register("start", new StartScreen(screens));
        screens.register("main", new MainScreen(screens));
        screens.register("log in", new LogInScreen(screens));
        screens.register("register", new RegisterUserScreen(screens));

        screens.show("start");
        frame.setVisible(true);



    }
}
