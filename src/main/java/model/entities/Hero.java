package model.entities;

import java.awt.Point;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.google.common.base.Strings;
import utilities.EntityStatus;

public final class Hero implements Entity {
    private final String name;
    private final int maxHP;
    private int currentHP;
    private final int attack;
    private final int defense;
    private final EntityType entityType;
    private EntityStatus entityStatus;
    private final MovementType movementType;
    private Point position;

    public Hero(final String name, final int maxHP, final int attack, final int defense, final MovementType movementType, final Point initialPosition) {
        this.name = Strings.nullToEmpty(name);
        this.maxHP = maxHP;
        this.attack = attack;
        this.defense = defense;
        this.movementType = movementType;
        this.position = new Point(initialPosition);
        this.currentHP = this.maxHP;
        this.entityType = EntityType.HERO;
        this.entityStatus = EntityStatus.ALIVE;
    }

    @Override
    public void move(final Point newPosition) {
        this.position = new Point(newPosition);
    }

    @Override
    public List<String> getInfo() {
        return new ArrayList<String>(Arrays.asList(new String[]{this.name, String.valueOf(this.maxHP), String.valueOf(this.currentHP), 
                                                                  String.valueOf(this.attack), String.valueOf(this.defense), 
                                                                  this.entityType.toString(), this.entityStatus.toString(), this.movementType.toString()}));
    }

    @Override
    public int getMaxHP() {
        return this.maxHP;
    }

    @Override
    public int getCurrentHP() {
        return this.currentHP;
    }

    @Override
    public Point getPosition() {
        return this.position;
    }

    @Override
    public EntityType getType() {
        return this.entityType;
    }

    @Override
    public EntityStatus getStatus() {
        return this.entityStatus;
    }
    @Override
    public void loseHP(final int damage) {
        this.currentHP -= damage;
    }

    @Override
    public void setStatus(final EntityStatus status) {
        this.entityStatus = status;
    }

    @Override
    public MovementType getMovementType() {
        return this.movementType;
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

}
