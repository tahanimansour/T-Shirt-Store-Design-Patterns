package decorator.features;

import decorator.abstracts.ShirtFeatureDecorator;
import factory.interfaces.TShirtComponent;

public class BlueColorFeature extends ShirtFeatureDecorator {

    public BlueColorFeature(TShirtComponent shirt) {
        super(shirt);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " Blue Color";
    }

    @Override
    public String formSize() {
        return super.formSize() + " + Blue color applied";
    }
}