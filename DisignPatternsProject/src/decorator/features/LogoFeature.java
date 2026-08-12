package decorator.features;

import decorator.abstracts.ShirtFeatureDecorator;
import factory.interfaces.TShirtComponent;

public class LogoFeature extends ShirtFeatureDecorator {

    public LogoFeature(TShirtComponent shirt) {
        super(shirt);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " Bird Logo";
    }

    @Override
    public String formSize() {
        return super.formSize() + " + Bird Logo added";
    }
}