package model.entities;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 
 * Functional class for entity related stuff.
 *
 */
public final class Entities {
    private Entities() {
    }

    public static List<AttackType> getAllAttackTypes() {
        return Stream.of(AttackType.SWORD, AttackType.POLEARM, AttackType.BOW, AttackType.NONE)
                .collect(Collectors.toList());
    }

    public static List<MovementType> getAllMovementTypes() {
        return Stream.of(MovementType.FEET, MovementType.FLYING, MovementType.NONE).collect(Collectors.toList());
    }

}
