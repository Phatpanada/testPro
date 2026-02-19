package view;

import javax.swing.*;
import java.awt.*;

// public class MainFrame extends JFrame {

//     private CardLayout cardLayout;
//     private JPanel mainPanel;

//     public MainFrame() {
//         setTitle("Market Booking System");
//         setSize(800,600);
//         setDefaultCloseOperation(EXIT_ON_CLOSE);

//         cardLayout = new CardLayout();
//         mainPanel = new JPanel(cardLayout);

//         add(mainPanel);
//         setVisible(true);
//     }

//     public void addView(JPanel panel, String name){
//         mainPanel.add(panel,name);
//     }

//     public void showView(String name){
//         cardLayout.show(mainPanel,name);
//     }
// }
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private CardLayout cardLayout;

    public MainFrame() {
        cardLayout = new CardLayout();
        setLayout(cardLayout);

        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void addView(JPanel panel, String name) {
        add(panel, name);
    }

    public void showView(String name) {
        cardLayout.show(getContentPane(), name);
    }
    
}

