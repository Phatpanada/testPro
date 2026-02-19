package model;

import java.util.ArrayList;
import java.util.List;

public class MarketModel {

    private List<Stall> stalls = new ArrayList<>();

    public List<Stall> getStalls() {
        return stalls;
    }

    public void addStall(Stall stall) {
        stalls.add(stall);
    }
}
