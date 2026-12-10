package gui;

import model.Event;
import service.Service;
import utility.ScreenManager;

import javax.swing.*;
import java.awt.*;

public class EventDetailedScreen extends GUI{

    JLabel titleLabel;
    JPanel titlePanel;
    JLabel commentLabel;
    JLabel informationLabel;

    public EventDetailedScreen(ScreenManager screens, Service service) {
        super(screens, service);
    }

    @Override
    protected void buildContent() {

        Event event = service.getSelectedEvent();

        titlePanel = makePanel();
        root.add(titlePanel, BorderLayout.NORTH);
        titleLabel = makeLabel(event.getInformation().getTitle());
        titlePanel.add(titleLabel);




        root.add(makeButton("Gå tilbage", () -> screens.show("view events")), BorderLayout.SOUTH);

    }
}
