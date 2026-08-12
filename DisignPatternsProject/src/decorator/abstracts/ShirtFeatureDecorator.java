package decorator.abstracts;

import factory.interfaces.TShirtComponent;

public abstract class ShirtFeatureDecorator implements TShirtComponent {

    protected TShirtComponent shirt;

    public ShirtFeatureDecorator(TShirtComponent shirt) {
        this.shirt = shirt;
    }

    @Override
    public String getDescription() {
        return this.shirt.getDescription();
    }

    @Override
    public String formSize() {
        return this.shirt.formSize();
    }
}