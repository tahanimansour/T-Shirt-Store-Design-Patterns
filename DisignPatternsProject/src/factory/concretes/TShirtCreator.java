package factory.concretes;

import factory.abstracts.BaseTShirt;

public class TShirtCreator {

    public static BaseTShirt createTShirt(String size, String region) {

        switch (size.toLowerCase()) {

            case "small":
                return new SmallSizeShirt(region);

            case "medium":
                return new MediumSizeShirt(region);

            case "large":
                return new LargeSizeShirt(region);

            default:
                throw new IllegalArgumentException("Unknown size");
        }
    }
}