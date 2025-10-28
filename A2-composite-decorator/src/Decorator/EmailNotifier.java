package Decorator;

import Composite.Packable;

public class EmailNotifier extends PackableDecorator {
    public EmailNotifier(Packable wrapped) {
        super(wrapped);
    }

    @Override public String describe() {
        String base =  wrapped.describe();
        System.out.println("Send email: " + base);
        return base;
    }
}
