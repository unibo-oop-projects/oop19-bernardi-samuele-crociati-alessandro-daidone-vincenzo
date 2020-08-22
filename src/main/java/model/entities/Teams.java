package model.entities;

import java.util.List;
import java.util.stream.Collectors;

import utilities.EntityStatus;

/**
 * 
 * Functional class for entity related stuff.
 *
 */
public final class Teams {
    private Teams() {
    }

    private static List<Hero> getAliveMembersInTeam(final List<Hero> team) {
        return team.stream().filter(h -> h.getStatus().equals(EntityStatus.ALIVE)).collect(Collectors.toList());
    }

    public static boolean isTeamExhausted(final List<Hero> team) {
        final List<Hero> aliveMembers = getAliveMembersInTeam(team);
        return aliveMembers.stream()
                .filter(h -> h.getAttackStatus().equals(AttackStatus.EXHAUSTED)
                        && h.getMovementStatus().equals(MovementStatus.EXHAUSTED))
                .count() == getAliveMembersInTeam(team).size();
    }

    public static void energizeAllTeam(final List<Hero> team) {
        getAliveMembersInTeam(team).stream().forEach(Entity::energize);
    }
}
