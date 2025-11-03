package SmartHome;

import owner.IOwner;

public interface ISmartHomeSystem {
    void addOwner(IOwner owner);
    void removeOwner(IOwner owner);
    void notifyOwners();
}