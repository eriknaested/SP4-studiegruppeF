package gui;

import service.Service;
import utility.ScreenManager;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import model.Event;


public class EventScreen extends GUI {

    private DefaultListModel<Event> model;
    private JList<Event> list;

    public EventScreen(ScreenManager screens, Service service) {
        super(screens, service);
    }

    @Override
    protected void buildContent() {
        model = new DefaultListModel<>();
        list = new JList<>(model);

        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setVisibleRowCount(10);
        list.setFixedCellHeight(40);
        list.setFixedCellWidth(400);
        list.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && list.getSelectedValue() != null) {
                onEventSelected(list.getSelectedValue());
            }
        });
        list.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> l, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                String text = ((Event) value).toListString();

                JLabel label = (JLabel) super.getListCellRendererComponent(l, text, index, isSelected, cellHasFocus);

                Border line = BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY);
                Border space = BorderFactory.createEmptyBorder(0, 15, 0, 15);
                label.setBorder(BorderFactory.createCompoundBorder(line, space));

                return label;
            }
        });
        list.setFont(new Font(Font.MONOSPACED, Font.BOLD, 25));

        JPanel centerPanel = makePanel();
        centerPanel.setLayout(new BorderLayout());
        centerPanel.add(new JScrollPane(list), BorderLayout.CENTER);

        JPanel titlePanel = makePanel();
        centerPanel.add(titlePanel, BorderLayout.NORTH);
        titlePanel.add(makeLabel("Events"), BorderLayout.CENTER);

        root.add(centerPanel);
        root.add(makeButton("Log out", this::onLogOutClicked), BorderLayout.SOUTH);

        model.addAll(allEvents);

        root.add(makeButton("Gå tilbage", () -> screens.show("main")), BorderLayout.SOUTH);

    }

    private void onEventSelected(Event event) {
        screens.setLastScreen(this);
        service.setSelectedEvent(event);
        list.clearSelection();
        screens.show("event details");
    }

    @Override
    public String toString() {
        return "view events";
    }
}
