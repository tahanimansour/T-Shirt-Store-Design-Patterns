package observer.concretes;

import observer.interfaces.Observer;

public class StoreOwner implements Observer {

    @Override
    public String update(int smallSales, int mediumSales, int largeSales) {
        return "\n[TRACKER UPDATE] Store Owner Notified:"
                + "\nSales Stats -> Small: " + smallSales
                + " | Medium: " + mediumSales
                + " | Large: " + largeSales;
    }
}