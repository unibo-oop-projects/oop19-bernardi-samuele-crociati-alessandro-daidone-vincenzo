package model.entities;

import java.awt.Point;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import utilities.EntityStatus;

/**
 * Abstract entity.
 *
 */
public abstract class EntityAbstract implements Entity {

    private final String name;
    private final int maxHP;
    private int currentHP;
    private final int attack;
    private final int defense;
    private final EntityType entityType;
    private EntityStatus entityStatus;
    private final MovementType movementType;
    private final AttackType attackType;
    private Point position;

    /**
     * Defines an entity.
     */
    EntityAbstract(final String name, final int maxHP, final int attack, final int defense, final EntityType entityType,
            final EntityStatus entityStatus, final MovementType movementType, final AttackType attackType,
            final Point initialPosition) {
        this.name = name;
        this.maxHP = maxHP;
        this.currentHP = this.maxHP;
        this.attack = attack;
        this.defense = defense;
        this.entityType = entityType;
        this.entityStatus = entityStatus;
        this.movementType = movementType;
        this.attackType = attackType;
        this.position = new Point(initialPosition);
    }

    protected abstract int calculateDamage(int incomingDamage);

    @Override
    public final void loseHP(final int incomingDamage) {
        this.currentHP -= this.calculateDamage(incomingDamage);
    }

    @Override
    public final void move(final Point newPosition) {
        if (this.movementType != MovementType.NONE) {
            this.position = new Point(newPosition);
        }
    }

    @Override
    public final List<String> getInfo() {
        return new ArrayList<String>(Arrays.asList(new String[] { this.name, String.valueOf(this.maxHP),
                String.valueOf(this.currentHP), String.valueOf(this.attack), String.valueOf(this.defense),
                this.entityType.toString(), this.entityStatus.toString(), this.movementType.toString(),
                this.attackType.toString(), this.position.toString() }));
    }

    @Override
    public final int getMaxHP() {
        return this.maxHP;
    }

    @Override
    public final int getCurrentHP() {
        return this.currentHP;
    }

    /**
     * @return the attack
     */
    public int getAttack() {
        return this.attack;
    }

    /**
     * @return the defense
     */
    public int getDefense() {
        return this.defense;
    }

    @Override
    public final EntityType getType() {
        return this.entityType;
    }

    @Override
    public final EntityStatus getStatus() {
        return this.entityStatus;
    }

    @Override
    public final void setStatus(final EntityStatus status) {
        this.entityStatus = status;
    }

    @Override
    public final MovementType getMovementType() {
        return this.movementType;
    }

    @Override
    public final AttackType getAttackType() {
        return this.attackType;
    }

    @Override
    public final Point getPosition() {
        return this.position;
    }

}
