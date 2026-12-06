package characters.creatures.lycanthropes;

import java.util.List;

import enums.DominanceRank;

import java.util.List;

public class Pack {
    private final String location;
    private final List<Lycanthrope> members;

    public Pack(String location, List<Lycanthrope> members) {
        this.location = location;
        this.members = members;
    }

    /**
     * Retourne la localisation de la meute.
     *
     * @return localisation de la meute
     */
    public String getLocation() {
        return location;
    }

    /**
     * Retourne la liste des membres de la meute.
     *
     * @return liste des membres de la meute
     */
    public List<Lycanthrope> getMembers() {
        return members;
    }

    /**
     * Retourne si le lycanthrope qui doit baisser en rang est le dernier de son rang dans son genre.
     *
     * @param lycanthrope   lycanthrope susceptible de baisser de rang
     * @param rank          rang dans la meute
     * @return true si le lycanthrope devant baisser en rang est le dernier de celui-ci dans son genre, sinon false
     */
    public boolean isLastOfGenderAtRank(Lycanthrope lycanthrope, DominanceRank rank) {
        for (Lycanthrope member : members){
            if (member != lycanthrope && member.getGender() == lycanthrope.getGender() && member.getRank() == rank){
                return false;
            }
        }
        return true;
    }

    public void addMember(Lycanthrope lycanthrope) {
        if (!members.contains(lycanthrope)){
            members.add(lycanthrope);
        }
    }
}