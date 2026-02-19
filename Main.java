import model.*;
import view.*;
import controller.*;

public class Main {
    public static void main(String[] args){

        MarketModel model = new MarketModel();

        MainFrame frame = new MainFrame();

        OwnerView ownerView = new OwnerView();
        BookingView bookingView = new BookingView();

        frame.addView(ownerView,"OWNER");
        frame.addView(bookingView,"BOOK");
        frame.showView("OWNER");


        new OwnerController(model,ownerView);
        new BookingController(model,bookingView);

        frame.showView("OWNER"); // เปลี่ยนตาม role
    }
}
//5555