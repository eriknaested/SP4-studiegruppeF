package gui;

import service.Service;
import utility.ScreenManager;

import javax.swing.*;

public class UserDetailedScreen extends GUI{

    JPanel centerPanel;

    protected UserDetailedScreen(ScreenManager screens, Service service) {
        super(screens, service);
    }

    @Override
    protected void buildContent() {
        centerPanel = makePanel();



        root.add(centerPanel);
        root.add(makeButton("Gå tilbage", this::onBackClicked));
    }

    public void onBackClicked() {
        screens.show("main");
    }

}
