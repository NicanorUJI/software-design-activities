package Decorator;

import Composite.Packable;

public class SmsNotifier extends PackableDecorator {
    public SmsNotifier(Packable wrapped) {
        super(wrapped);
    }

    @Override public String describe() {
        String base =  wrapped.describe();
        System.out.println("Send sms: " + base);
        return base;
    }
}
