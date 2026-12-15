
package gui;

import service.Service;
import utility.ScreenManager;

import javax.swing.*;
import java.awt.*;
import java.time.Year;

public class RegisterUserScreen extends GUI {

    private JTextField nameField;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JTextField emailField;
    private JComboBox<Integer> birthYearBox;

    public RegisterUserScreen(ScreenManager screens, Service service) {
        super(screens, service);
    }

    @Override
    protected void buildContent() {
        JPanel center = makePanel();

        JPanel textFieldContainer = makePanel();
        textFieldContainer.setLayout(
                new BoxLayout(textFieldContainer, BoxLayout.Y_AXIS)
        );

        center.add(textFieldContainer, BorderLayout.CENTER);
        textFieldContainer.setBackground(Theme.BACKGROUND);
        textFieldContainer.setPreferredSize(new Dimension(550, 500));

        addFields(textFieldContainer);

        root.add(makeButton("Gå tilbage", () -> screens.show("start")),
                BorderLayout.SOUTH);

        textFieldContainer.add(
                makeButton("Registrer bruger", this::onRegisterClicked)
        );

        root.add(center);
    }

    private void addFields(JPanel panel) {
        nameField = addTextField(panel, "Navn");
        usernameField = addTextField(panel, "Brugernavn");

        passwordField = makePasswordField();
        addField(panel, "Adgangskode", passwordField);

        emailField = addTextField(panel, "Email-adresse");

        addBirthYearField(panel);
    }

    private JTextField addTextField(JPanel panel, String labelText) {
        JTextField field = makeTextField();
        addField(panel, labelText, field);
        return field;
    }

    private void addField(JPanel panel, String labelText, JComponent field) {
        JLabel label = makeLabel(labelText);

        label.setLabelFor(field);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);
        panel.add(field);
    }

    private void addBirthYearField(JPanel panel) {
        birthYearBox = makeComboBox();

        int currentYear = Year.now().getValue();
        int minimumAge = 60;

        for (int year = currentYear - minimumAge;
             year >= currentYear - 120;
             year--) {
            birthYearBox.addItem(year);
        }

        addField(panel, "Fødselsår", birthYearBox);
    }

    private void onRegisterClicked() {
        String name = nameField.getText();
        String username = usernameField.getText().trim();
        char[] password = passwordField.getPassword();
        String email = emailField.getText().trim();
        int birthYear = birthYearBox.getItemAt(
                birthYearBox.getSelectedIndex()
        );

        boolean registerSuccess = service.userRegister(
                name, username, password, email, birthYear
        );

        if (registerSuccess) {
            JOptionPane.showMessageDialog(root, "Registrering lykkedes!");
            screens.show("start");
        } else {
            JOptionPane.showMessageDialog(
                    root,
                    "Brugernavn eksisterer allerede"
            );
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
