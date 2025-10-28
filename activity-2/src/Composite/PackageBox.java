package Composite;

import java.awt.*;
import java.util.ArrayList;

public class PackageBox implements Packable {
    private String label;
    private ArrayList<Packable> children = new ArrayList<>();

    public PackageBox(String label) {
        this.label = label;
    }

    public void add(Packable packable) {
        System.out.println("Adding " + packable.name());
        children.add(packable);
    }

    @Override
    public int units() {
        return children.stream().mapToInt(Packable::units).sum();
    }

    @Override
    public String name() {
        return label;
    }

    @Override
    public String describe() {
        return "This package contains " + units() + " units";
    }
}
