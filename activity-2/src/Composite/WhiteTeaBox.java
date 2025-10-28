package Composite;

public class WhiteTeaBox implements Packable {
    @Override
    public int units() {
        return 60;
    }

    @Override
    public String name() {
        return "White Tea";
    }

    @Override
    public String describe() {
        return "White tea box: " + units() + " units";
    }
}
