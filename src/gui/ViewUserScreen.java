package gui;

import utility.ScreenManager;

import javax.swing.*;
import java.awt.*;

public class ViewUserScreen extends GUI {

    public ViewUserScreen(ScreenManager screens) {
        super(screens);
    }

    @Override
    protected void buildContent() {
        JPanel centerPanel = makePanel();





        root.add(centerPanel);
        root.add(makeButton("Log out", this::onLogOutClicked), BorderLayout.SOUTH);
    }
}
