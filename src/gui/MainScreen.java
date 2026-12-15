package gui;

import service.Service;
import utility.ScreenManager;

import javax.swing.*;
import java.awt.*;

public class MainScreen extends GUI {

    public MainScreen(ScreenManager screens, Service service) {
        super(screens, service);
    }

    @Override
    protected void buildContent() {
        JPanel centerPanel = makePanel();
        centerPanel.setLayout(new FlowLayout());

        JButton viewEventsButton = makeButton("Events", this::onViewEventsClicked);
        JButton viewProfileButton = makeButton("Profil", this::onViewProfileClicked);

        viewEventsButton.setPreferredSize(bigButtonSize);
        viewProfileButton.setPreferredSize(bigButtonSize);
        viewEventsButton.setFont(Theme.BODY_LARGE);
        viewProfileButton.setFont(Theme.BODY_LARGE);

        centerPanel.add(viewEventsButton);
        centerPanel.add(viewProfileButton);

        root.add(centerPanel);
        root.add(makeButton("Log ud", this::onLogOutClicked), BorderLayout.SOUTH);
    }

    private void onViewEventsClicked() {
        screens.setLastScreen(this);
        screens.show("view events");
    }

    private void onViewProfileClicked() {
        screens.setLastScreen(this);
        service.setViewedUser(service.getCurrentUser());
        screens.show("view user");
    }

    @Override
    public String toString() {
        return "main";
    }
}
