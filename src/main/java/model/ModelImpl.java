package model;

import java.awt.Point;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.google.common.collect.ImmutableList;

import javafx.util.Pair;
import model.entities.Entity;
import model.entities.Hero;
import model.utilities.exceptions.MismatchedPlayerTurnException;
import model.utilities.exceptions.TeamAlreadyFullException;

public final class ModelImpl implements Model {
    private static final int DEFAULT_TEAM_SIZE = 4;
    private static final int DEFAULT_STARTING_SELECTION_POSITION = 0;
    private static final PlayerTurn DEFAULT_STARTING_PLAYER = PlayerTurn.PLAYER_ONE;
    private static final GameStatus DEFAULT_STARTING_GAME_STATUS = GameStatus.UNINITIALIZED;

    private final List<Pair<Hero, Boolean>> heroPool;
    private final List<Hero> team1;
    private final List<Hero> team2;
    private PlayerTurn curPlayerTurn;
    private final GameStatus curGameStatus;
    private final int teamSize;
    private int selectionPosition;

    public ModelImpl() {
        this(Collections.emptyList(), DEFAULT_TEAM_SIZE, DEFAULT_STARTING_PLAYER, DEFAULT_STARTING_GAME_STATUS,
                DEFAULT_STARTING_SELECTION_POSITION);
    }

    public ModelImpl(final Collection<Hero> heroPool, final int teamSize, final PlayerTurn startingPlayer,
            final GameStatus startingGameStatus, final int startingPosition) {
        this.team1 = new ArrayList<>();
        this.team2 = new ArrayList<>();
        this.heroPool = new ArrayList<>();
        heroPool.stream().forEach(h -> this.addHeroToPool(h));
        this.teamSize = teamSize > 0 ? teamSize : DEFAULT_TEAM_SIZE;
        this.curPlayerTurn = startingPlayer;
        this.curGameStatus = startingGameStatus;
        this.selectionPosition = startingPosition > 0 ? startingPosition : DEFAULT_STARTING_SELECTION_POSITION;
    }

    @Override
    public List<Hero> getTeamOne() {
        return ImmutableList.copyOf(team1);
    }

    @Override
    public List<Hero> getTeamTwo() {
        return ImmutableList.copyOf(team2);
    }

    @Override
    public PlayerTurn getPlayerTurn() {
        return this.curPlayerTurn;
    }

    @Override
    public GameStatus getGameStatus() {
        return this.curGameStatus;
    }

    @Override
    public List<Entity> getAliveEntities() {
        return Collections.emptyList();
    }

    @Override
    public void addToTeamOne(final Hero hero) throws TeamAlreadyFullException, MismatchedPlayerTurnException {
        if (this.curPlayerTurn != PlayerTurn.PLAYER_ONE) {
            throw new MismatchedPlayerTurnException();
        }
        if (team1.size() < teamSize) {
            this.team1.add(Objects.requireNonNull(hero));
        } else {
            throw new TeamAlreadyFullException();
        }
    }

    @Override
    public void addToTeamTwo(final Hero hero) throws TeamAlreadyFullException, MismatchedPlayerTurnException {
        if (this.curPlayerTurn != PlayerTurn.PLAYER_TWO) {
            throw new MismatchedPlayerTurnException();
        }
        if (team2.size() < teamSize) {
            this.team2.add(Objects.requireNonNull(hero));
        } else {
            throw new TeamAlreadyFullException();
        }
    }

    @Override
    public List<Hero> getHeroPool() {
        return ImmutableList.copyOf(this.heroPool.stream().map(Pair::getKey).collect(Collectors.toList()));
    }

    public void addHeroToPool(final Hero hero) {
        this.heroPool.add(new Pair<>(Objects.requireNonNull(hero), true));
    }

    @Override
    public void changeTurn() {
        this.curPlayerTurn = this.curPlayerTurn == PlayerTurn.PLAYER_ONE ? PlayerTurn.PLAYER_TWO
                : PlayerTurn.PLAYER_ONE;
    }

    @Override
    public List<String> getSelectionInfo() {
        return null;
    }

    @Override
    public List<String> getCurrentHeroInfo() {
        return null;
    }

    @Override
    public Point getCurrentPosition() {
        return null;
    }

    @Override
    public void nextSelectionPicker() {
        if (this.selectionPosition < this.heroPool.size()) {
            this.selectionPosition++;
        }
    }

    @Override
    public void previousSelectionPicker() {
        if (this.selectionPosition > 0) {
            this.selectionPosition--;
        }
    }

    @Override
    public void selectPicker() throws TeamAlreadyFullException, MismatchedPlayerTurnException {
        final var p = this.heroPool.get(this.selectionPosition);
        if (p.getValue()) {
            if (this.curPlayerTurn == PlayerTurn.PLAYER_ONE) {
                if (this.team1.size() < this.teamSize) {
                    this.addToTeamOne(p.getKey());
                    this.changeTurn();
                }
            } else {
                if (this.team2.size() < this.teamSize) {
                    this.addToTeamTwo(p.getKey());
                    this.changeTurn();
                }
            }
        }
    }

    @Override
    public List<String> getPickerSelectionInfo() {
        return this.heroPool.get(this.selectionPosition).getKey().getInfo();
    }

    @Override
    public int getCurrentSelectionPosition() {
        return this.selectionPosition;
    }
}
