package gui;

import service.Service;
import utility.ScreenManager;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class LogInScreen extends GUI{

    JTextField usernameField;
    JPasswordField passwordField;

    public LogInScreen(ScreenManager screens, Service service) {
        super(screens, service);
    }

    @Override
    protected void buildContent() {
        JPanel header = makeHeader("Pensionist");

        JPanel centerPanel = makePanel();
        centerPanel.setLayout(new FlowLayout());

        JPanel textFieldContainer = makePanel();
        textFieldContainer.setLayout(new BoxLayout(textFieldContainer, BoxLayout.Y_AXIS));
        centerPanel.add(textFieldContainer, BorderLayout.CENTER);
        textFieldContainer.setBackground(Theme.BACKGROUND);
        textFieldContainer.setPreferredSize(new Dimension(550, 500));

        usernameField = makeTextField();
        JLabel usernameLabel = makeLabel("Brugernavn");
        usernameLabel.setLabelFor(usernameField);
        usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        usernameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        textFieldContainer.add(usernameLabel);
        textFieldContainer.add(usernameField);

        textFieldContainer.add(Box.createVerticalStrut(10));

        passwordField = makePasswordField();
        JLabel passwordLabel = makeLabel("Adgangskode");
        passwordLabel.setLabelFor(passwordField);
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        textFieldContainer.add(passwordLabel);
        textFieldContainer.add(passwordField);

        textFieldContainer.add(Box.createVerticalStrut(10));

        usernameField.setPreferredSize(new Dimension(500, 40));
        passwordField.setPreferredSize(new Dimension(500, 40));

        JButton logInButton = makeButton("Log ind", this::onLoginClicked);
        textFieldContainer.add(logInButton);

        root.add(makeButton("Gå tilbage", () -> screens.show("start")), BorderLayout.SOUTH);
        root.add(centerPanel, BorderLayout.CENTER);
    }

    public void onLoginClicked() {
        String username = usernameField.getText().trim();
        char[] password = passwordField.getPassword();

        boolean loginSuccess = service.userLogin(username, password);
        Arrays.fill(password, '\0'); //password ryddes efter brug

        if (loginSuccess) {
            JOptionPane.showMessageDialog(root, "Login lykkedes!");
            screens.show("main");
        } else {
            JOptionPane.showMessageDialog(root, "Brugernavn eller adgangskode er forkert");
        }
    }

    @Override
    public void onShow() {
        usernameField.setText("");
        passwordField.setText("");
    }
}
