package gui;

import service.Service;
import utility.ScreenManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class MainScreen extends GUI implements KeyListener {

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

        root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_P, InputEvent.SHIFT_DOWN_MASK), "shiftP");
        root.getActionMap().put("shiftP", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                onShiftP();
            }
        });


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

    private void onShiftP() {
        Theme.switchTheme();
        screens.show("main");
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}
