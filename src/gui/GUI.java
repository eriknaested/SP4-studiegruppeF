package gui;

import model.Event;
import service.Service;
import utility.ScreenManager;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public abstract class GUI{

    private String title = "PensionistHub";
    protected final ScreenManager screens;
    protected JPanel root;
    protected Dimension bigButtonSize = new Dimension(700, 250);
    protected Dimension mediumButtonSize = new Dimension();
    protected Dimension smallButtonSize = new Dimension();

    protected Service service;
    protected ArrayList<Event> allEvents;

    protected GUI(ScreenManager screens, Service service) {
        this.service = service;
        this.screens = screens;
        allEvents = service.getEvents();
    }

    public final JPanel build() {
        root = new JPanel(new BorderLayout());
        makeHeader(title);
        buildContent();

        return root;
    }

    protected abstract void buildContent();
    public void onShow() {}               // called when screen becomes visible

    // Shared helpers that gui.StartScreen, gui.MainScreen, etc. can reuse
    protected JButton makeButton(String text, Runnable action) {
        JButton b = new JButton(text);
        b.setBackground(Theme.BACKGROUND);
        b.setFont(Theme.BODY);
        b.setForeground(Theme.FONT_COLOR);
        b.setFocusPainted(false);
        b.addActionListener(e -> action.run());
        return b;
    }

    protected JLabel makeLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Theme.FONT_COLOR);
        label.setFont(Theme.BODY);
        return label;
    }

    protected JPanel makePanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Theme.MAIN_THEME);
        return panel;
    }

    protected JTextField makeTextField() {
        JTextField textField = new JTextField(35);
        textField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        textField.setFont(Theme.BODY);

        textField.setForeground(Theme.FONT_COLOR);
        textField.setBackground(Theme.BACKGROUND);
        return textField;
    }

    protected JPasswordField makePasswordField() {
        JPasswordField passwordField = new JPasswordField(35);
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        passwordField.setFont(Theme.BODY);

        passwordField.setForeground(Theme.FONT_COLOR);
        passwordField.setBackground(Theme.BACKGROUND);
        return passwordField;
    }

    protected void makeHeader(String text) {
        JPanel headerPanel = makePanel();
        root.add(headerPanel, BorderLayout.NORTH);

        JLabel headerLabel = makeLabel(text);

        headerLabel.setFont(Theme.TITLE);
        headerLabel.setForeground(Theme.FONT_COLOR);
        headerPanel.add(headerLabel, BorderLayout.CENTER);
    }

    protected JComboBox<Integer> makeComboBox () {
        JComboBox<Integer> comboBox = new JComboBox<>();
        comboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        return comboBox;
    }

    protected void onLogOutClicked() {
        service.setCurrentUser(null);
        screens.show("start");
    }

    protected void setSmallFont(Container container) {
        for (Component c : container.getComponents()) {
            c.setFont(c.getFont().deriveFont(18f));
        }
    }

}
