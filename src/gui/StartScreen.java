package gui;

import service.Service;
import utility.ScreenManager;

import javax.swing.*;
import java.awt.*;

public class StartScreen extends GUI {

    public StartScreen (ScreenManager screens, Service service) {
        super(screens, service);
    }

    @Override
    protected void buildContent() {

        JPanel center = makePanel();
        center.setLayout(new FlowLayout());

        JButton buttonLogIn = makeButton("Log ind", () -> screens.show("log in"));
        JButton buttonRegisterUser = makeButton("Opret ny bruger", () -> screens.show("register"));

        buttonLogIn.setPreferredSize(bigButtonSize);
        buttonRegisterUser.setPreferredSize(bigButtonSize);
        buttonLogIn.setFont(Theme.BODY_LARGE);
        buttonRegisterUser.setFont(Theme.BODY_LARGE);

        center.add(buttonLogIn);
        center.add(buttonRegisterUser);

        root.add(center, BorderLayout.CENTER);
    }
}
