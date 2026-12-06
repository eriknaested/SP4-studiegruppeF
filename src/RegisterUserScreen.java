import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentEvent;
import java.time.Year;

public class RegisterUserScreen extends GUI{


    protected RegisterUserScreen(ScreenManager screens) {
        super(screens);
    }

    @Override
    protected void buildContent() {
        JPanel header = makeHeader("PensionistHub");

        JPanel center = makePanel();

        JPanel textFieldContainer = makePanel();
        textFieldContainer.setLayout(new BoxLayout(textFieldContainer, BoxLayout.Y_AXIS));
        center.add(textFieldContainer, BorderLayout.CENTER);
        textFieldContainer.setBackground(Theme.BACKGROUND);
        textFieldContainer.setPreferredSize(new Dimension(550, 500));

        addFields(textFieldContainer);
        root.add(makeButton("Gå tilbage", () -> screens.show("start")), BorderLayout.SOUTH);


        root.add(center);

    }

    private void addFields(JPanel panel) {
        JTextField nameField = makeTextField();
        JLabel nameLabel = makeLabel("Navn");
        nameLabel.setLabelFor(nameField);
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        nameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(nameLabel);
        panel.add(nameField);

        JTextField usernameField = makeTextField();
        JLabel usernameLabel = makeLabel("Brugernavn");
        usernameLabel.setLabelFor(usernameField);
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(usernameLabel);
        panel.add(usernameField);

        JPasswordField passwordField = makePasswordField();
        JLabel passwordLabel = makeLabel("Adgangskode");
        passwordLabel.setLabelFor(passwordField);
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(passwordLabel);
        panel.add(passwordField);

        JTextField emailField = makeTextField();
        JLabel emailLabel = makeLabel("Email-adresse");
        emailLabel.setLabelFor(emailField);
        emailLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        emailField.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(emailLabel);
        panel.add(emailField);

        JComboBox<Integer> birthYearBox = makeComboBox();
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
}
