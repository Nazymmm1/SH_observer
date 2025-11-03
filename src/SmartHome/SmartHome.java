package SmartHome;

import owner.IOwner;
import java.util.*;

public class SmartHome implements ISmartHomeSystem {
    private List<IOwner> owners = new ArrayList<>();
    private List<String> systems = new ArrayList<>();
    private String ON=" ON";

    @Override
    public void addOwner(IOwner owner) {
        owners.add(owner);
        System.out.println(owner.getClass().getSimpleName() + " added.");
    }

    @Override
    public void removeOwner(IOwner owner) {
        owners.remove(owner);
        System.out.println(owner.getClass().getSimpleName() + " removed.");
    }

    public void addSystem(String systemName) {
        systems.add(systemName);
        System.out.println("\n[" + systemName + " system added]");
        notifyOwnersWithMessage(systemName + " system added to SmartHome!");
    }

    public void removeSystem(String systemName) {
        if (systems.remove(systemName)) {
            System.out.println("\n[" + systemName + " system removed]");
            notifyOwnersWithMessage(systemName + " system removed from SmartHome!");
        } else {
            System.out.println(systemName + " system not found!");
        }
    }

    public void motionDetected() {
        System.out.println("\n[Motion detected! Updating systems...]");
        List<String> status = new ArrayList<>();

        for (String system : systems) {
            String message = system + ON;
            System.out.println(message);
            status.add(message);
        }

        notifyOwners(status);
    }

    @Override
    public void notifyOwners() {
        notifyOwners(systems);
    }

    private void notifyOwners(List<String> message) {
        for (IOwner o : owners) {
            o.update(message);
        }
    }
    private void notifyOwnersWithMessage(String message) {
        for (IOwner o : owners) {
            o.update(List.of(message));
        }
    }
}