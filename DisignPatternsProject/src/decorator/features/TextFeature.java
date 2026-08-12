package decorator.features;

import decorator.abstracts.ShirtFeatureDecorator;
import factory.interfaces.TShirtComponent;

public class TextFeature extends ShirtFeatureDecorator {

    public TextFeature(TShirtComponent shirt) {
        super(shirt);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " nice day!";
    }

    @Override
    public String formSize() {
        return super.formSize() + " + Text 'nice day!' added";
    }
}