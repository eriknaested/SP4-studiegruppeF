import gui.*;
import utility.ScreenManager;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        JFrame frame = new JFrame("PensionistHub");
//        ImageIcon icon = new ImageIcon("UI-images/logo.png");
//        frame.setIconImage(icon.getImage());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1280, 720);
        frame.setResizable(false);

        ScreenManager screens = new ScreenManager(frame);

        screens.registerScreens();

        screens.show("start");
        frame.setVisible(true);



    }
}
