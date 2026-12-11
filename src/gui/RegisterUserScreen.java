package gui;

import service.Service;
import utility.ScreenManager;

import javax.swing.*;
import java.awt.*;
import java.time.Year;

public class RegisterUserScreen extends GUI{

    JTextField nameField;
    JTextField usernameField;
    JPasswordField passwordField;
    JTextField emailField;
    JComboBox<Integer> birthYearBox;

    public RegisterUserScreen(ScreenManager screens, Service service) {
        super(screens, service);
    }

    @Override
    protected void buildContent() {

        JPanel center = makePanel();

        JPanel textFieldContainer = makePanel();
        textFieldContainer.setLayout(new BoxLayout(textFieldContainer, BoxLayout.Y_AXIS));
        center.add(textFieldContainer, BorderLayout.CENTER);
        textFieldContainer.setBackground(Theme.BACKGROUND);
        textFieldContainer.setPreferredSize(new Dimension(550, 500));

        addFields(textFieldContainer);
        root.add(makeButton("Gå tilbage", () -> screens.show("start")), BorderLayout.SOUTH);
        textFieldContainer.add(makeButton("Registrer bruger", this::onRegisterClicked));

        root.add(center);
    }

    private void addFields(JPanel panel) {
        nameField = makeTextField();
        JLabel nameLabel = makeLabel("Navn");
        nameLabel.setLabelFor(nameField);
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        nameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(nameLabel);
        panel.add(nameField);

        usernameField = makeTextField();
        JLabel usernameLabel = makeLabel("Brugernavn");
        usernameLabel.setLabelFor(usernameField);
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(usernameLabel);
        panel.add(usernameField);

        passwordField = makePasswordField();
        JLabel passwordLabel = makeLabel("Adgangskode");
        passwordLabel.setLabelFor(passwordField);
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(passwordLabel);
        panel.add(passwordField);

        emailField = makeTextField();
        JLabel emailLabel = makeLabel("Email-adresse");
        emailLabel.setLabelFor(emailField);
        emailLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        emailField.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(emailLabel);
        panel.add(emailField);

        birthYearBox = makeComboBox();
        JLabel birthYearLabel = makeLabel("Fødselsår");
        int currentYear = Year.now().getValue();
        int minimumAge = currentYear - 60;
        for (int year = minimumAge; year >= currentYear - 120; year--) {
            birthYearBox.addItem(year);
        }
        birthYearBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        birthYearLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(birthYearLabel, Component.LEFT_ALIGNMENT);
        panel.add(birthYearBox, Component.LEFT_ALIGNMENT);birthYearBox = makeComboBox();
        JLabel birthYearLabel = makeLabel("Fødselsår");
        int currentYear = Year.now().getValue();
        int minimumAge = currentYear - 60;
        for (int year = minimumAge; year >= currentYear - 120; year--) {
            birthYearBox.addItem(year);
        }
        birthYearBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        birthYearLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(birthYearLabel, Component.LEFT_ALIGNMENT);
        panel.add(birthYearBox, Component.LEFT_ALIGNMENT);birthYearBox = makeComboBox();
        JLabel birthYearLabel = makeLabel("Fødselsår");
        int currentYear = Year.now().getValue();
        int minimumAge = currentYear - 60;
        for (int year = minimumAge; year >= currentYear - 120; year--) {
            birthYearBox.addItem(year);
        }
        birthYearBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        birthYearLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(birthYearLabel, Component.LEFT_ALIGNMENT);
        panel.add(birthYearBox, Component.LEFT_ALIGNMENT);birthYearBox = makeComboBox();
        JLabel birthYearLabel = makeLabel("Fødselsår");
        int currentYear = Year.now().getValue();
        int minimumAge = currentYear - 60;
        for (int year = minimumAge; year >= currentYear - 120; year--) {
            birthYearBox.addItem(year);
        }
        birthYearBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        birthYearLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(birthYearLabel, Component.LEFT_ALIGNMENT);
        panel.add(birthYearBox, Component.LEFT_ALIGNMENT);birthYearBox = makeComboBox();
        JLabel birthYearLabel = makeLabel("Fødselsår");
        int currentYear = Year.now().getValue();
        int minimumAge = currentYear - 60;
        for (int year = minimumAge; year >= currentYear - 120; year--) {
            birthYearBox.addItem(year);
        }
        birthYearBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        birthYearLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(birthYearLabel, Component.LEFT_ALIGNMENT);
        panel.add(birthYearBox, Component.LEFT_ALIGNMENT);birthYearBox = makeComboBox();
        JLabel birthYearLabel = makeLabel("Fødselsår");
        int currentYear = Year.now().getValue();
        int minimumAge = currentYear - 60;
        for (int year = minimumAge; year >= currentYear - 120; year--) {
            birthYearBox.addItem(year);
        }
        birthYearBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        birthYearLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(birthYearLabel, Component.LEFT_ALIGNMENT);
        panel.add(birthYearBox, Component.LEFT_ALIGNMENT);
    }

    public void onRegisterClicked() {
        String name = nameField.getText();
        String username = usernameField.getText().trim();
        char[] password = passwordField.getPassword();
        String email = emailField.getText().trim();
        int birthYear = birthYearBox.getItemAt(birthYearBox.getSelectedIndex());

        boolean registerSuccess = service.userRegister(name, username, password, email, birthYear);

        try {
            if (registerSuccess) {
                JOptionPane.showMessageDialog(root, "Registrering lykkedes!");
                screens.show("start");
            } else {
                JOptionPane.showMessageDialog(root, "Brugernavn eksisterer allerede");
            }
        } catch (NullPointerException e) {

        }
    }

    @Override
    public void onShow() {
        nameField.setText("");
        usernameField.setText("");
        passwordField.setText("");
        emailField.setText("");
        birthYearBox.setToolTipText("");
    }
}
