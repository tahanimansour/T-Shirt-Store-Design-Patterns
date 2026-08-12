package singleton;

import java.util.ArrayList;

import observer.interfaces.Observer;
import observer.interfaces.Subject;

public class StoreManager implements Subject {

    private ArrayList<Observer> observers = new ArrayList<>();

    private static StoreManager instance = new StoreManager();

    private int smallCount = 0;
    private int mediumCount = 0;
    private int largeCount = 0;


    private StoreManager() {

    }


    public static StoreManager getStoreManager() {
        return instance;
    }


    public void registerSale(String size) {

        if (size.equalsIgnoreCase("small"))
            smallCount++;

        else if (size.equalsIgnoreCase("medium"))
            mediumCount++;

        else if (size.equalsIgnoreCase("large"))
            largeCount++;

        this.notifyObservers();
    }


    @Override
    public void addObserver(Observer o) {
        observers.add(o);
    }


    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }


    @Override
    public void notifyObservers() {

        for (Observer observer : observers) {
            System.out.println(observer.update(smallCount, mediumCount, largeCount));
        }
    }
}