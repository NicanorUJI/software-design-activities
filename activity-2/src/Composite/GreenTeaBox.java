package Composite;

public class GreenTeaBox implements Packable{
    @Override
    public int units() {
        return 24;
    }

    @Override
    public String name() {
        return "Green Tea";
    }

    @Override
    public String describe() {
        return "Green tea box: " + units() + " units";
    }
}
