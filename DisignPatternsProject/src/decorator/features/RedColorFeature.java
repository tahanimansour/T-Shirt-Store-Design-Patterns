package decorator.features;

import decorator.abstracts.ShirtFeatureDecorator;
import factory.interfaces.TShirtComponent;

public class RedColorFeature extends ShirtFeatureDecorator {

    public RedColorFeature(TShirtComponent shirt) {
        super(shirt);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " Red Color";
    }

    @Override
    public String formSize() {
        return super.formSize() + " + Red color applied";
    }
}