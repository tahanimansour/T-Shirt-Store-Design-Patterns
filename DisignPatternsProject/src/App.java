import factory.interfaces.*;
import factory.concretes.*;

import decorator.features.*;

import observer.concretes.*;

import singleton.*;


public class App {

    public static void main(String[] args) {


        StoreManager storeManager = StoreManager.getStoreManager();


        StoreOwner owner = new StoreOwner();

        storeManager.addObserver(owner);



        String region = "China";


        TShirtComponent order1 =
                TShirtCreator.createTShirt("large", region);


        order1 = new BlueColorFeature(order1);

        order1 = new LogoFeature(order1);


        System.out.println(
                "A person from " + region +
                " ordered a " + order1.getDescription()
        );


        System.out.println(order1.formSize());


        storeManager.registerSale("large");



        region = "Middle East";


        TShirtComponent order2 =
                TShirtCreator.createTShirt("large", region);


        order2 = new RedColorFeature(order2);

        order2 = new TextFeature(order2);


        System.out.println(
                "A person from " + region +
                " ordered a " + order2.getDescription()
        );


        System.out.println(order2.formSize());


        storeManager.registerSale("large");


        region = "Asia";

TShirtComponent order3 =
        TShirtCreator.createTShirt("large", region);

order3 = new BlueColorFeature(order3);

order3 = new TextFeature(order3);


System.out.println(
        "A person from " + region +
        " ordered a " + order3.getDescription()
);

System.out.println(order3.formSize());

storeManager.registerSale("large");

    }
}