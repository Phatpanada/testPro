package controller;

import model.*;
import view.*;

import java.awt.*;
import java.awt.event.*;

public class OwnerController {

    private MarketModel model;
    private OwnerView view;

    public OwnerController(MarketModel model, OwnerView view){
        this.model = model;
        this.view = view;

        view.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e){
                model.addStall(new Stall(e.getX(), e.getY(), 80, 80, 100));
                view.repaint();
            }
        });
    }
}
