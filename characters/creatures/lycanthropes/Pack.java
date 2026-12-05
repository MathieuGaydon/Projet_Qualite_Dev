package characters.creatures.lycanthropes;

import java.util.List;

public class Pack {
    private final String location;
    private final List<Lycanthrope> members;

    public Pack(String location, List<Lycanthrope> members) {
        this.location = location;
        this.members = members;
    }

    public String getLocation() {
        return location;
    }

    public List<Lycanthrope> getMembers() {
        return members;
    }
}