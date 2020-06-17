package model.entities;

import java.awt.Point;
import java.util.List;

import utilities.EntityStatus;

public final class Obstacle implements Entity {

    @Override
    public void move(final Point newPosition) {
        // TODO Auto-generated method stub

    }

    @Override
    public List<String> getInfo() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public int getMaxHP() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public int getCurrentHP() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public Point getPosition() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public EntityType getType() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public EntityStatus getStatus() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void loseHP(final int damage) {
        // TODO Auto-generated method stub

    }

    @Override
    public void setStatus(final EntityStatus status) {
        // TODO Auto-generated method stub

    }

    @Override
    public MovementType getMovement() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public String getResource() {
        // TODO Auto-generated method stub
        return null;
    }

}
