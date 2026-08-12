package factory.abstracts;

import factory.interfaces.TShirtComponent;

public abstract class BaseTShirt implements TShirtComponent {

    protected String name;
    protected String description;

    @Override
    public String getDescription() {
        return name + " " + description;
    }

    @Override
    public abstract String formSize();
}