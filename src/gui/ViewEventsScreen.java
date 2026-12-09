package gui;

import utility.ScreenManager;

import javax.swing.*;
import java.awt.*;

public class ViewEventsScreen extends GUI {

    public ViewEventsScreen(ScreenManager screens) {
        super(screens);
    }

    @Override
    protected void buildContent() {
        JPanel centerPanel = makePanel();



        root.add(centerPanel);
        root.add(makeButton("Log out", this::onLogOutClicked), BorderLayout.SOUTH);
    }
}
