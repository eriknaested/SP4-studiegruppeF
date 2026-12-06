import javax.swing.*;
import java.awt.*;

public class LogInScreen extends GUI{

    protected LogInScreen(ScreenManager screens) {
        super(screens);
    }

    @Override
    protected void buildContent() {
        JPanel header = makeHeader("PensionistHub");

        JPanel center = makePanel();
        center.setLayout(new FlowLayout());

        JPanel textFieldContainer = makePanel();
        textFieldContainer.setLayout(new BoxLayout(textFieldContainer, BoxLayout.Y_AXIS));
        center.add(textFieldContainer, BorderLayout.CENTER);
        textFieldContainer.setBackground(Theme.BACKGROUND);
        textFieldContainer.setPreferredSize(new Dimension(550, 500));

        JTextField usernameField = makeTextField();
        JLabel usernameLabel = makeLabel("Brugernavn");
        usernameLabel.setLabelFor(usernameField);
        usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        usernameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        textFieldContainer.add(usernameLabel);
        textFieldContainer.add(usernameField);

        textFieldContainer.add(Box.createVerticalStrut(10));

        JPasswordField passwordField = makePasswordField();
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

        JButton logInButton = makeButton("Log ind", (/* check for login */) -> screens.show("main"));
        JButton backButton = makeButton("Gå tilbage", () -> screens.show("start"));

        textFieldContainer.add(logInButton);
        textFieldContainer.add(backButton);

        root.add(center, BorderLayout.CENTER);


    }
}
