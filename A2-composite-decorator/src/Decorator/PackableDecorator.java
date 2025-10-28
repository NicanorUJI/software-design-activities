package Decorator;

import Composite.Packable;

public class PackableDecorator implements Packable {
    protected final Packable wrapped;

    protected PackableDecorator(Packable wrapped) {
        this.wrapped = wrapped;
    }

    @Override public int units() { return wrapped.units(); }
    @Override public String name() { return wrapped.name(); }
    @Override public String describe() { return wrapped.describe(); }
}
