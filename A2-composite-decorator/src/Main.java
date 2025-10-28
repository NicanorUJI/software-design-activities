import Composite.GreenTeaBox;
import Composite.Packable;
import Composite.PackageBox;
import Composite.WhiteTeaBox;
import Decorator.EmailNotifier;
import Decorator.SmsNotifier;

public class Main {
    public static void main(String[] args) {
        System.out.println("Tea packing demo");

        PackageBox p1 = new PackageBox("Tea Package 1");
        p1.add(new WhiteTeaBox());
        p1.add(new WhiteTeaBox());
        p1.add(new GreenTeaBox());

        PackageBox p2 = new PackageBox("Tea Package 2");
        p2.add(new GreenTeaBox());
        p2.add(new GreenTeaBox());
        p2.add(new WhiteTeaBox());

        PackageBox asia = new PackageBox("Package to Asia");
        asia.add(p1);
        asia.add(p2);

        Packable notifier = new EmailNotifier(new SmsNotifier(asia));

        System.out.println(notifier.describe());
        System.out.println("Package to Asia contains " + notifier.units() + " tea units");
    }
}