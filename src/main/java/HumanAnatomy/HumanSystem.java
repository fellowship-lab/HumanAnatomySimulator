package HumanAnatomy;

import java.util.ArrayList;
import java.util.List;

public abstract class HumanSystem {
    String systemName;
    List<Organ> organs = new ArrayList<>();

    public String getSystemName() {
        return systemName;
    }

    public void setSystemName(String systemName) {
        this.systemName = systemName;
    }

    public abstract void performFunction();
}
