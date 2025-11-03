package owner;

import java.util.List;

public class SmartHomeOwner implements IOwner {
    private String name;

    public SmartHomeOwner(String name) {
        this.name = name;
    }

    @Override
    public void update(List<String> systems) {
        System.out.println(name + " received update: " + systems);
    }

    public String getName() {
        return name;
    }
}