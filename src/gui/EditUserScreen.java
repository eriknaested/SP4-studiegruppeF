package gui;

import model.Event;
import model.User;
import service.Service;
import utility.ScreenManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class EditUserScreen extends GUI {

    private JPanel centerPanel;
    private JPanel infoPanel;
//    private JPanel editableInfoTextPanel;
    private JPanel infoTextPanel;
    private JPanel eventsPanel;
    private JScrollPane eventsScrollPane;

    private boolean isCurrentUser;
    private User viewedUser;
    private ArrayList<Event> viewedUserEvents;
    private static final DateTimeFormatter LIST_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy 'kl.' HH:mm");


    public EditUserScreen(ScreenManager screens, Service service) {
        super(screens, service);
    }

    @Override
    protected void buildContent() {
        viewedUser = service.getViewedUser();
        isCurrentUser = service.getCurrentUser().equals(viewedUser);
        viewedUserEvents = service.getEventsForUser(viewedUser);

        centerPanel = makePanel();
        centerPanel.add(createInfoPanel());

        root.add(centerPanel);

        if (isCurrentUser) {
            createEditButtons();
        } else {
        }
        JButton button = makeButton("Gå tilbage", this::onBackClicked);
        root.add(button, BorderLayout.SOUTH);
    }

    private JPanel createInfoPanel() {
        infoPanel = makePanel();
        infoPanel.setLayout(new BorderLayout(10, 0));

        ImageIcon icon = new ImageIcon(viewedUser.getImagePath());
        Image scaled = icon.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
        JLabel picture = new JLabel(new ImageIcon(scaled));
        picture.setVerticalAlignment(SwingConstants.TOP);

        JPanel topRow = makePanel();
        topRow.setLayout(new BorderLayout(15, 0));
        topRow.add(createInfoTextPanel(), BorderLayout.CENTER);
        topRow.add(picture, BorderLayout.EAST);
        topRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        topRow.setPreferredSize(new Dimension(Integer.MAX_VALUE, 250));

//        JPanel editable = createEditableInfoTextPanel();
//        editable.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel container = makePanel();
        container.setLayout(new BoxLayout(container, BoxLayout.PAGE_AXIS));
        container.add(topRow);
        container.add(createBioPanel());
        container.add(Box.createRigidArea(new Dimension(10, 15)));
//        container.add(editable);
        container.setPreferredSize(new Dimension(700, 500));

        infoPanel.add(container, BorderLayout.CENTER);
        infoPanel.add(createEventsPanel(), BorderLayout.EAST);
        return infoPanel;
    }

    private JPanel createInfoTextPanel() {
        infoTextPanel = makePanel();
        infoTextPanel.setLayout(new BoxLayout(infoTextPanel, BoxLayout.PAGE_AXIS));

        Dimension space = new Dimension(10, 5);

        JLabel idLabel = makeLabel("ID: " + viewedUser.getId());
        JLabel nameLabel = makeLabel("Name: " + viewedUser.getName());
        JLabel usernameLabel = makeLabel("Brugernavn: " + viewedUser.getUsername());
        JLabel emailLabel = makeLabel("E-mail: " + viewedUser.getEmail());
        JLabel birthYearLabel = makeLabel("Fødselsår: " + viewedUser.getBirthYear() + " (" + viewedUser.getAge() + ")");

        infoTextPanel.add(idLabel);
        infoTextPanel.add(Box.createRigidArea(space));
        infoTextPanel.add(nameLabel);
        infoTextPanel.add(usernameLabel);
        infoTextPanel.add(Box.createRigidArea(space));
        infoTextPanel.add(emailLabel);
        infoTextPanel.add(Box.createRigidArea(space));
        infoTextPanel.add(birthYearLabel);
        infoTextPanel.add(Box.createRigidArea(new Dimension(10, 20)));


        return infoTextPanel;
    }

    private JPanel createBioPanel() {
        JPanel panel = makePanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.PAGE_AXIS));

        JLabel bioLabel = makeLabel("Bio: ");
        JTextArea bioTextArea = new JTextArea(viewedUser.getBio());
        bioTextArea.setLineWrap(true);
        bioTextArea.setWrapStyleWord(true);
        bioTextArea.setEditable(false);
        bioTextArea.setOpaque(true);
        bioTextArea.setBackground(Theme.BACKGROUND_TINT);
        bioTextArea.setBorder(new EmptyBorder(5, 0, 5, 0));
        bioTextArea.setFont(new Font("Arial", Font.PLAIN, 18));
        bioTextArea.setForeground(Theme.FONT_COLOR);
        bioTextArea.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(bioLabel);
        panel.add(bioTextArea);
        return panel;
    }

//    private JPanel createEditableInfoTextPanel() {
//        editableInfoTextPanel = makePanel();
//        editableInfoTextPanel.setLayout(new BoxLayout(editableInfoTextPanel, BoxLayout.PAGE_AXIS));
//
//        Dimension space = new Dimension(10, 5);
//
//        JLabel usernameLabel = makeLabel("Brugernavn: " + viewedUser.getUsername());
//        JLabel emailLabel = makeLabel("E-mail: " + viewedUser.getEmail());
//        JLabel birthYearLabel = makeLabel("Fødselsår: " + viewedUser.getBirthYear() + " (" + viewedUser.getAge() + ")");
//        JLabel bioLabel = makeLabel("Bio: ");
//
//        JTextArea bioTextArea = new JTextArea(viewedUser.getBio());
//        bioTextArea.setLineWrap(true);
//        bioTextArea.setWrapStyleWord(true);
//        bioTextArea.setEditable(false);
//        bioTextArea.setOpaque(true);
//        bioTextArea.setBackground(Theme.BACKGROUND_TINT);
//        bioTextArea.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));
//        bioTextArea.setBorder(new EmptyBorder(5, 0, 5, 0));
//        bioTextArea.setFont(new Font("Arial", Font.PLAIN, 18));
//        bioTextArea.setForeground(Theme.FONT_COLOR);
//        bioTextArea.setAlignmentX(Component.LEFT_ALIGNMENT);
//
//        editableInfoTextPanel.add(usernameLabel);
//        editableInfoTextPanel.add(Box.createRigidArea(space));
//        editableInfoTextPanel.add(emailLabel);
//        editableInfoTextPanel.add(Box.createRigidArea(space));
//        editableInfoTextPanel.add(birthYearLabel);
//        editableInfoTextPanel.add(Box.createRigidArea(new Dimension(10, 20)));
//        editableInfoTextPanel.add(bioLabel);
//        editableInfoTextPanel.add(bioTextArea);
//
//        return editableInfoTextPanel;
//    }

    private JPanel createEventsPanel() {

        eventsPanel = makePanel();
        eventsPanel.setLayout(
                new BoxLayout(eventsPanel, BoxLayout.PAGE_AXIS)
        );
        eventsPanel.setBackground(Theme.BACKGROUND_TINT);

        JPanel titlePanel = makePanel();
        titlePanel.add(makeLabel("Tilmeldte events"), BorderLayout.CENTER);
        setSmallFont(titlePanel);

        eventsScrollPane = new JScrollPane(eventsPanel);
        eventsScrollPane.setPreferredSize(new Dimension(350, 250));
        eventsScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        eventsScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        eventsScrollPane.getVerticalScrollBar().setUnitIncrement(16);

        JPanel container = makePanel();
        container.setLayout(new BorderLayout());
        container.add(titlePanel, BorderLayout.NORTH);
        container.add(eventsScrollPane, BorderLayout.CENTER);

        updateEvents();

        return container;
    }

    private void createEditButtons() {
        JButton editButton = makeButton("Rediger profil", this::onEditClicked);
        editButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        infoTextPanel.add(Box.createRigidArea(new Dimension(10, 20)));
        infoTextPanel.add(editButton);
    }

    private void updateEvents() {
        viewedUserEvents = service.getEventsForUser(viewedUser);

        eventsPanel.removeAll();

        if (viewedUserEvents.isEmpty()) {
            eventsPanel.add(makeLabel("Ikke tilmeldt events"));
        } else {
            for (Event event : viewedUserEvents) {
                String startTime = event.getInformation().getStartTime().format(LIST_FORMAT);
                String title = event.getInformation().getTitle();
                JLabel label = makeLabel(title + ", " + startTime);
                label.setAlignmentX(Component.LEFT_ALIGNMENT);
                label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                label.setToolTipText("Se event");
                label.addMouseListener(new java.awt.event.MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        onEventClicked(event);
                    }
                });
                eventsPanel.add(label);
            }
        }
        setSmallFont(eventsPanel);
        eventsPanel.revalidate();
        eventsPanel.repaint();
    }

    private void onEditClicked() {
        JTextField usernameField = new JTextField(viewedUser.getUsername());
        JTextField emailField = new JTextField(viewedUser.getEmail());
        JTextArea bioField = new JTextArea(viewedUser.getBio(), 4, 20);
        bioField.setLineWrap(true);
        bioField.setWrapStyleWord(true);

        JComboBox<Integer> birthYearBox = makeComboBox();
        int currentYear = Year.now().getValue();
        for (int year = currentYear - 60; year >= currentYear - 120; year--) {
            birthYearBox.addItem(year);
        }
        birthYearBox.setSelectedItem(viewedUser.getBirthYear());

        Object[] fields = {
                "Brugernavn:", usernameField,
                "E-mail:", emailField,
                "Fødselsår:", birthYearBox,
                "Bio:", new JScrollPane(bioField)
        };

        int result = JOptionPane.showConfirmDialog(root, fields, "Rediger profil",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String newUsername = usernameField.getText().trim();
        String newEmail = emailField.getText().trim();
        int newBirthYear = (Integer) birthYearBox.getSelectedItem();
        String newBio = bioField.getText().trim();

        service.updateUser(newUsername, newEmail, newBirthYear, newBio);

        screens.show("view user");
    }

    private void onBackClicked() {
        service.setViewedUser(null);
        if (screens.getLastScreenName().equals("event details")) {
            screens.show(screens.getLastScreenName());
        } else {
            screens.show("main");
        }
    }

    private void onEventClicked(Event event) {
        screens.setLastScreen(this);

        service.setSelectedEvent(event);
        screens.show("event details");
    }

    @Override
    public String toString() {
        return "view user";
    }
}
