package gui;

import service.Service;
import utility.ScreenManager;

import javax.swing.*;
import java.awt.*;

public class EditUserScreen extends GUI {

    public EditUserScreen(ScreenManager screens, Service service) {
        super(screens, service);
    }

    @Override
    protected void buildContent() {
        JPanel centerPanel = makePanel();


        root.add(centerPanel);
        root.add(makeButton("Gå tilbage", () -> screens.show("main")), BorderLayout.SOUTH);
    }
}
