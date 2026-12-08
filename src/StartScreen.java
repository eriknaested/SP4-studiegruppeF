import javax.swing.*;
import java.awt.*;

public class StartScreen extends GUI {

    public StartScreen (ScreenManager screens) {
        super(screens);
    }

    @Override
    protected void buildContent() {
        JPanel header = makeHeader("PensionistHub");

        JPanel center = makePanel();
        center.setLayout(new FlowLayout());

        JButton buttonLogIn = makeButton("Log ind", () -> screens.show("log in"));
        JButton buttonRegisterUser = makeButton("Opret ny bruger", () -> screens.show("register"));

        buttonLogIn.setPreferredSize(new Dimension(700, 250));
        buttonRegisterUser.setPreferredSize(new Dimension(700, 250));

        center.add(buttonLogIn);
        center.add(buttonRegisterUser);

        root.add(center, BorderLayout.CENTER);
    }
}
