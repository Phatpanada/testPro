package model;

import java.awt.Rectangle;

public class Stall {
    private Rectangle rect;
    private boolean booked;
    private double price;

    public Stall(int x, int y, int w, int h, double price) {
        this.rect = new Rectangle(x,y,w,h);
        this.price = price;
        this.booked = false;
    }

    public Rectangle getRect() { return rect; }
    public boolean isBooked() { return booked; }
    public void setBooked(boolean booked) { this.booked = booked; }
    public double getPrice() { return price; }
}
