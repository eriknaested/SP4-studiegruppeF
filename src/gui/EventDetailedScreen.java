package gui;

import model.Comment;
import model.Event;
import model.Information;
import model.User;
import service.Service;
import utility.ScreenManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class EventDetailedScreen extends GUI{

    private JLabel titleLabel;
    private JPanel titlePanel;
    private JPanel commentPanel;
    private JLabel commentLabel;
    private JPanel informationPanel;
    private JLabel availableSpotsLabel;
    private JPanel infoTextPanel;
    private JPanel participantsPanel;
    private JScrollPane participantsScrollPane;
    private JButton joinLeaveToggleButton;
    private JScrollPane commentScrollPane;
    private JTextArea descriptionTextArea;
    private Event event;
    private ArrayList<Comment> comments;
    private JPanel commentListPanel;
    private JTextArea commentInput;
    private static final DateTimeFormatter LIST_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy 'kl.' HH:mm");
    private static final DateTimeFormatter LIST_FORMAT_END_TIME = DateTimeFormatter.ofPattern("'kl.' HH:mm");
    private String sinceComment;


    public EventDetailedScreen(ScreenManager screens, Service service) {
        super(screens, service);
    }

    @Override
    protected void buildContent() {
        JPanel centerPanel = makePanel();
        centerPanel.setLayout(new BorderLayout());

        event = service.getSelectedEvent();

        titlePanel = makePanel();
        root.add(titlePanel, BorderLayout.NORTH);
        titleLabel = makeLabel(event.getInformation().getTitle());
        titleLabel.setFont(Theme.TITLE);
        titlePanel.add(titleLabel);

        informationPanel = createInfoPanel();
        centerPanel.add(informationPanel, BorderLayout.NORTH);


        createCommentSection(centerPanel);


        root.add(centerPanel, BorderLayout.CENTER);

        joinLeaveToggleButton = makeButton("Deltag", this::onJoinLeaveClicked);

        JPanel buttonPanel = makePanel();
        buttonPanel.add(joinLeaveToggleButton);


        buttonPanel.add(makeButton("Gå tilbage", this::onBackClicked));
        root.add(buttonPanel, BorderLayout.SOUTH);

    }

    private void createCommentSection(JPanel centerPanel) {
        comments = event.getComments();

        commentPanel = makePanel();
        commentPanel.setLayout(new BorderLayout(0, 5));
        commentPanel.setPreferredSize(new Dimension(700, 300));

        commentLabel = makeLabel("Kommentarfelt");
        commentLabel.setHorizontalAlignment(SwingConstants.CENTER);
        commentPanel.add(commentLabel, BorderLayout.NORTH);

        commentListPanel = new JPanel();
        commentListPanel.setLayout(new BoxLayout(commentListPanel, BoxLayout.PAGE_AXIS));

        commentScrollPane = new JScrollPane((commentListPanel));
        commentScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        commentScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        commentScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        commentPanel.add(commentScrollPane, BorderLayout.CENTER);
        JPanel inputPanel = makePanel();
        inputPanel.setLayout(new BorderLayout(5, 0));

        commentInput = new JTextArea(3, 30);
        commentInput.setLineWrap(true);
        commentInput.setWrapStyleWord(true);

        inputPanel.add(new JScrollPane(commentInput), BorderLayout.CENTER);
        inputPanel.add(makeButton("Send", this::onPostComment), BorderLayout.EAST);

        commentPanel.add(inputPanel, BorderLayout.SOUTH);

        refreshComments();

        commentScrollPane.setPreferredSize(new Dimension(200, 200));

        centerPanel.add(commentPanel, BorderLayout.SOUTH);
    }

    private void refreshComments() {
        comments = event.getComments();
        commentListPanel.removeAll();

        if (comments == null || comments.isEmpty()) {
            commentListPanel.add(new JLabel("Ingen kommentarer endnu"));
        } else {
            for (Comment comment : comments) {
                commentListPanel.add(createCommentCard(comment));
                commentListPanel.add(Box.createVerticalStrut(5));
            }
        }

        commentListPanel.revalidate();
        commentListPanel.repaint();
    }

    private JPanel createInfoPanel() {
        JPanel info = makePanel();
        info.setLayout(new BorderLayout(10, 0));

        info.add(createInfoTextPanel(), BorderLayout.CENTER);
        info.add(createParticipantsPanel(), BorderLayout.EAST);

        return info;
    }

    private JPanel createParticipantsPanel() {
        participantsPanel = makePanel();
        participantsPanel.setLayout(new BoxLayout(participantsPanel, BoxLayout.PAGE_AXIS));
        participantsPanel.setBackground(Theme.BACKGROUND_TINT);

        JPanel titlePanel = makePanel();
        titlePanel.add(makeLabel("Deltagere"), BorderLayout.CENTER);
        setSmallFont(titlePanel);

        participantsScrollPane = new JScrollPane(participantsPanel);
        participantsScrollPane.setPreferredSize(new Dimension(200, 250));
        participantsScrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        participantsScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        participantsScrollPane.getVerticalScrollBar().setUnitIncrement(16);

        JPanel container = makePanel();
        container.setLayout(new BorderLayout());
        container.add(titlePanel, BorderLayout.NORTH);
        container.add(participantsScrollPane, BorderLayout.CENTER);

        refreshParticipants();

        return container;
    }

    private void refreshParticipants() {
        participantsPanel.removeAll();

        ArrayList<User> participants = event.getParticipants();
        if (participants.isEmpty()) {
            participantsPanel.add(makeLabel("Ingen deltagere endnu"));
        } else {
            for (User user : participants) {
                JLabel label = makeLabel(user.getUsername());
                label.setAlignmentX(Component.LEFT_ALIGNMENT);
                label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                label.setToolTipText("Se profil");
                label.addMouseListener(new java.awt.event.MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        onParticipantClicked(user);
                    }
                });
                participantsPanel.add(label);
            }
        }

        setSmallFont(participantsPanel);
        participantsPanel.revalidate();
        participantsPanel.repaint();
    }

    private JPanel createInfoTextPanel() {
        Dimension space = new Dimension(10, 5);

        Information eventInfo = event.getInformation();
        infoTextPanel = makePanel();
        infoTextPanel.setLayout(new BoxLayout(infoTextPanel, BoxLayout.PAGE_AXIS));
        String categories = String.join(", ", event.getInformation().getCategories());


        infoTextPanel.add(makeLabel("Tidspunkt: " + eventInfo.getStartTime().format(LIST_FORMAT)
                + " - " + eventInfo.getEndTime().format(LIST_FORMAT_END_TIME)));
        infoTextPanel.add(Box.createRigidArea(space));
        infoTextPanel.add(makeLabel("Lokation: " + eventInfo.getLocation()));
        infoTextPanel.add(Box.createRigidArea(space));
        infoTextPanel.add(makeLabel(categories));
        infoTextPanel.add(Box.createRigidArea(space));

        descriptionTextArea = new JTextArea(eventInfo.getDescription());
        descriptionTextArea.setLineWrap(true);
        descriptionTextArea.setWrapStyleWord(true);
        descriptionTextArea.setEditable(false);
        descriptionTextArea.setOpaque(false);
        infoTextPanel.add((descriptionTextArea));
        descriptionTextArea.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));
        EmptyBorder border = new EmptyBorder(5, 0, 5, 0);
        descriptionTextArea.setBorder(border);

        infoTextPanel.add(Box.createRigidArea(space));

        descriptionTextArea.setFont(new Font("Arial", Font.PLAIN, 18));
        descriptionTextArea.setForeground(Theme.FONT_COLOR);

        availableSpotsLabel = makeLabel("");

        availableSpotsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        descriptionTextArea.setAlignmentX(Component.LEFT_ALIGNMENT);

        infoTextPanel.add(availableSpotsLabel);
        updateAvailableSpots();
        infoTextPanel.add(Box.createRigidArea(space));

        return infoTextPanel;
    }

    private void updateAvailableSpots() {
        int available = event.getInformation().getMaxParticipants() - event.getParticipants().size();
        availableSpotsLabel.setText("Ledige pladser: " + available);
    }

    private void scrollToBottom() {
        SwingUtilities.invokeLater(() -> {
            JScrollBar bar = commentScrollPane.getVerticalScrollBar();
            bar.setValue(bar.getMaximum());

        });
    }

    private JComponent createCommentCard(Comment comment) {
        JPanel card = new JPanel(new BorderLayout(0, 3));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));


        JLabel header = new JLabel(comment.getAuthor().getUsername() + ", "
                + timeSinceComment(comment));
        header.setFont(header.getFont().deriveFont(Font.BOLD));

        JTextArea body = new JTextArea(comment.getText());
        body.setLineWrap(true);
        body.setWrapStyleWord(true);
        body.setEditable(false);
        body.setOpaque(false);

        card.add(header, BorderLayout.NORTH);
        card.add(body, BorderLayout.CENTER);

        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, card.getPreferredSize().height));
        return card;
    }

    private void onJoinLeaveClicked() {
        var user = service.getCurrentUser();

        if (event.getParticipants().contains(user)){
            service.leaveEvent(user, event);
            //event.getParticipants().remove(user);
        } else {
            //event.getParticipants().add(service.getCurrentUser());
            service.joinEvent(user, event);
        }

        updateJoinLeaveButton();
    }

    private void onPostComment() {
        String text = commentInput.getText().trim();
        if (text.isEmpty()) {
            return;
        }

        Comment comment = service.addComment(service.getCurrentUser(), event, text);

        if (comment == null) {
            JOptionPane.showMessageDialog(root, "Kommentaren kunne ikke gemmes");
            return;
        }

        commentInput.setText("");
        refreshComments();
        scrollToBottom();
    }

    private String timeSinceComment(Comment comment) {

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime commentCreatedAt = comment.getCreatedAt();

        long daysFromComment = ChronoUnit.DAYS.between(commentCreatedAt, now);
        long hoursFromComment = ChronoUnit.HOURS.between(commentCreatedAt, now);
        long minutesFromComment = ChronoUnit.MINUTES.between(commentCreatedAt, now);

        if (daysFromComment >= 1) {
            sinceComment = daysFromComment + " dage siden";
        } else if (hoursFromComment >= 1) {
            sinceComment = hoursFromComment + " timer siden";
        } else if (minutesFromComment >= 1) {
            sinceComment = minutesFromComment + " minutter siden";
        } else {
            sinceComment = "<1 minut siden";
        }
        return sinceComment;
    }

    @Override
    public void onShow() {
        updateJoinLeaveButton();
    }

    private void updateJoinLeaveButton(){
        boolean joined = event.getParticipants().contains(service.getCurrentUser());
        joinLeaveToggleButton.setText(joined ? "Afmeld" : "Deltag");
        updateAvailableSpots();
        refreshParticipants();
    }

    private void onParticipantClicked(User user) {
        screens.setLastScreen(this);

        service.setViewedUser(user);
        screens.show("view user");
    }

    private void onBackClicked() {
        if (screens.getLastScreenName().equals("view user")) {
            screens.show(screens.getLastScreenName());
        } else {
            screens.show("view events");
        }
    }

    @Override
    public String toString() {
        return "event details";
    }
}
