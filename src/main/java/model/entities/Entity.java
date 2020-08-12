/**
 * 
 */
package model.entities;

import java.awt.Point;
import java.util.List;

import utilities.EntityStatus;

/**
 * This is an Entity.
 */
public interface Entity {

    /**
     * Moves entity to the new position.
     * 
     * @param newPosition
     *            the new position
     * @throws IllegalStateException
     *             if the Entity is set to not be moved
     */
    void move(Point newPosition);

    /**
     * Returns the info of this entity.
     * 
     * @return a list of infos about the entity
     */

    List<String> getInfo();

    /**
     * @return the maxHP
     */
    int getMaxHP();

    /**
     * @return the currentHP
     */
    int getCurrentHP();

    /**
     * @return the position
     */
    Point getPosition();

    /**
     * @return the type
     */
    EntityType getType();

    /**
     * @return the status
     */
    EntityStatus getStatus();

    /**
     * inflicts damage to the entity.
     * 
     * @param incomingDamage
     *            the damage inflicted
     */
    void loseHP(int incomingDamage);

    /**
     * @param status
     *            the status to set
     */
    void setStatus(EntityStatus status);

    /**
     * @return the movement
     */
    MovementType getMovementType();

    /**
     * @return the attack type
     */
    AttackType getAttackType();

}
