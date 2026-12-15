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

        JButton buttonLogIn = makeButton("Log ind", this::onLoginClicked);
        JButton buttonRegisterUser = makeButton("Opret ny bruger", this::onRegisterClicked);

        buttonLogIn.setPreferredSize(bigButtonSize);
        buttonRegisterUser.setPreferredSize(bigButtonSize);
        buttonLogIn.setFont(Theme.BODY_LARGE);
        buttonRegisterUser.setFont(Theme.BODY_LARGE);

        center.add(buttonLogIn);
        center.add(buttonRegisterUser);

        root.add(center, BorderLayout.CENTER);
    }

    private void onLoginClicked() {
        screens.show("log in");
    }

    private void onRegisterClicked() {
        screens.show("register");
    }
}
