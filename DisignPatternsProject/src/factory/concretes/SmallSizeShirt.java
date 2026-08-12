package factory.concretes;

import factory.abstracts.BaseTShirt;

public class SmallSizeShirt extends BaseTShirt {

    public SmallSizeShirt(String region) {
        name = region + " Small T-Shirt";
        description = "Small size shirt";
    }

    @Override
    public String formSize() {
        return "Forming Small T-Shirt with region-based size";
    }
}