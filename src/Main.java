import gui.*;
import service.Service;
import utility.ScreenManager;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        JFrame frame = new JFrame();
        ImageIcon icon = new ImageIcon("UI-images/logo.png");
        frame.setIconImage(icon.getImage());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1280, 720);
        frame.setResizable(false);

        Service service = new Service();
        ScreenManager screens = new ScreenManager(frame);

        screens.registerScreens(service);

        screens.show("start");
        frame.setVisible(true);
    }
}
