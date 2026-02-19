package controller;

import model.*;
import view.*;

import java.awt.event.*;

public class BookingController {

    private MarketModel model;
    private BookingView view;

    public BookingController(MarketModel model, BookingView view){
        this.model = model;
        this.view = view;

        view.addMouseListener(new MouseAdapter(){
            public void mousePressed(MouseEvent e){
                for(Stall s : model.getStalls()){
                    if(s.getRect().contains(e.getPoint()) && !s.isBooked()){
                        s.setBooked(true);
                        view.repaint();
                    }
                }
            }
        });
    }
}
