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

    /**
     * 
     */
    public static final int INFO_NAME_POS = 0;
    /**
     * 
     */
    public static final int INFO_MAXHP_POS = 1;
    /**
     * 
     */
    public static final int INFO_CURRENTHP_POS = 2;
    /**
     * 
     */
    public static final int INFO_ATTACK_POS = 3;
    /**
     * 
     */
    public static final int INFO_DEFENSE_POS = 4;
    /**
     * 
     */
    public static final int INFO_ENTITYTYPE_POS = 5;
    /**
     * 
     */
    public static final int INFO_ENTITYSTATUS_POS = 6;
    /**
     * 
     */
    public static final int INFO_MOVEMENTTYPE_POS = 7;
    /**
     * 
     */
    public static final int INFO_ATTACKTYPE_POS = 8;
    /**
     * 
     */
    public static final int INFO_ATTACKSTATUS_POS = 9;
    /**
     * 
     */
    public static final int INFO_MOVEMENTSTATUS_POS = 10;
    /**
     * 
     */
    public static final int INFO_POSITION_POS = 11;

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
