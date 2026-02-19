package view;

import javax.swing.*;
import java.awt.*;

public class OwnerView extends JPanel {

    public OwnerView() {
    setBackground(Color.WHITE);
    setLayout(new BorderLayout());

    JLabel label = new JLabel("Owner Page", SwingConstants.CENTER);
    label.setFont(new Font("Arial", Font.BOLD, 30));

    add(label, BorderLayout.CENTER);
}


    @Override
protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    g.setColor(Color.BLACK);
    g.setFont(new Font("Arial", Font.BOLD, 40));
    g.drawString("Owner Page", 300, 200);
}

}
