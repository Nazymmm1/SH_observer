import SmartHome.SmartHome;
import owner.SmartHomeOwner;

public class Main {
    public static void main(String[] args) {
        SmartHome home = new SmartHome();

        SmartHomeOwner alice = new SmartHomeOwner("Alice");
        SmartHomeOwner bob = new SmartHomeOwner("Bob");

        home.addOwner(alice);
        home.addOwner(bob);
        home.addSystem("Light");
        home.motionDetected();

        home.removeOwner(alice);
        home.addSystem("AC");
        home.motionDetected();
        home.removeSystem("AC");
    }
}