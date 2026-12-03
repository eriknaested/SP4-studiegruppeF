import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.io.File;

public class MyFrame extends JFrame {

    Color softRed = new Color(85, 53, 57);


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

        JPanel panel1 = new JPanel();
        panel1.setBackground(softRed);

        JPanel panel2 = new JPanel();
        panel2.setBackground(softRed);

        this.setTitle(title);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false); //Vinduets størrelse kan ikke ændres
        this.setSize(1000, 1000);
        this.setLayout(null);
        this.setVisible(true);
        this.add(panel1);
        this.add(panel2);

        ImageIcon image = new ImageIcon(imagePath);
        this.setIconImage(image.getImage());
        this.getContentPane().setBackground(new Color(56, 85, 120));


    }
}
