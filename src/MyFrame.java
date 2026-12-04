import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

public class MyFrame extends JFrame {

    Color softRed = new Color(85, 53, 57);
    Color alternativeRed = new Color(120, 40, 40);
    Color softBlue = new Color(56, 85, 120);
    JButton button;


    MyFrame(String title, String imagePath){
//        Border border = BorderFactory.createLineBorder(Color.red);
//        JLabel label = new JLabel();
//        label.setText(title);
//        label.setHorizontalAlignment(JLabel.CENTER);
//        label.setVerticalAlignment(JLabel.TOP);
//        label.setBackground(Color.green);
//        label.setOpaque(true);
//        label.setBorder(border);
//        this.add(label);
        //label.setBounds(JLabel.CENTER, JLabel.TOP, 100, 20);
        this.setLayout(new BorderLayout(10, 10));

        addHeader(this);  //Add header
        addFooter(this);  //Add footer
        addPanel(this, softRed, 100, 100, BorderLayout.EAST);   //Add side panel 1
        addPanel(this, softRed, 100, 100, BorderLayout.WEST);   //Add side panel 2

        JPanel panel2 = new JPanel();
        panel2.setBackground(softRed);
        panel2.setPreferredSize(new Dimension(400, 400));

        button = new JButton("Button bing");
//        button.setBounds(185, 10, 100, 30);
        button.addActionListener(e -> System.out.println("onkel wonkel"));
        button.setFocusable(false);
        panel2.add(button);

        this.setTitle(title);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false); //Vinduets størrelse kan ikke ændres
        this.setSize(1280, 720);
        this.setVisible(true);

        //this.add(panel2, BorderLayout.EAST);

        ImageIcon image = new ImageIcon(imagePath);
        this.setIconImage(image.getImage());
        this.getContentPane().setBackground(softBlue);
    }

    private void addHeader(JFrame frame) {
        JPanel panel = new JPanel();
        panel.setBackground(softRed);
        panel.setPreferredSize(new Dimension(100, 100));

        frame.add(panel, BorderLayout.NORTH);
    }

    private void addFooter(JFrame frame) {
        JPanel panel = new JPanel();
        panel.setBackground(softRed);
        panel.setPreferredSize(new Dimension(100, 100));

        frame.add(panel, BorderLayout.SOUTH);
    }

    private void addPanel(JFrame frame, Color color, int width, int height, String placement) {
        Dimension dimension = new Dimension(width, height);
        JPanel panel = new JPanel();
        panel.setBackground(color);
        panel.setPreferredSize(dimension);

        frame.add(panel, placement);
    }
}
