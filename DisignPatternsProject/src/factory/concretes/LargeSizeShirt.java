package factory.concretes;

import factory.abstracts.BaseTShirt;

public class LargeSizeShirt extends BaseTShirt {

    public LargeSizeShirt(String region) {
        name = region + " Large T-Shirt";
        description = "Large size shirt";
    }

    @Override
    public String formSize() {
        return "Forming Large T-Shirt with region-based size";
    }
}