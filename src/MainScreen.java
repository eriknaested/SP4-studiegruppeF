import javax.swing.*;
import java.awt.*;

public class MainScreen extends GUI {

    public MainScreen(ScreenManager screens) {
        super(screens);
    }

    @Override
    protected void buildContent() {
        JPanel header = makeHeader("PensionistHub");


        root.add(new JLabel("Main screen"), BorderLayout.NORTH);
        root.add(makeButton("Log out", this::onLogOutClicked), BorderLayout.SOUTH);
    }

    public void onLogOutClicked() {
        screens.show("start");
    }
}
