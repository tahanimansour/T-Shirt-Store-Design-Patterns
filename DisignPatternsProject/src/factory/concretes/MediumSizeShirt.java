package factory.concretes;

import factory.abstracts.BaseTShirt;

public class MediumSizeShirt extends BaseTShirt {

    public MediumSizeShirt(String region) {
        name = region + " Medium T-Shirt";
        description = "Medium size shirt";
    }

    @Override
    public String formSize() {
        return "Forming Medium T-Shirt with region-based size";
    }
}