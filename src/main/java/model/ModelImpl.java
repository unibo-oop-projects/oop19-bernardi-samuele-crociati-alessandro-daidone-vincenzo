package model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.google.common.collect.ImmutableList;

import javafx.util.Pair;
import model.entities.AttackStatus;
import model.entities.AttackType;
import model.entities.Entity;
import model.entities.Hero;
import model.entities.MovementStatus;
import model.utilities.ActionPerformed;
import model.utilities.ModelStatus;
import model.utilities.TerrainType;
import model.utilities.exceptions.MismatchedPlayerTurnException;
import model.utilities.exceptions.TeamAlreadyFullException;
import utilities.EntityStatus;

public final class ModelImpl implements Model {
    private static final int DEFAULT_MAP_HEIGTH = 8;
    private static final int DEFAULT_TEAM_SIZE = 4;
    private static final int DEFAULT_STARTING_PICKER_SELECTION_POSITION = 0;
    private static final PlayerTurn DEFAULT_STARTING_PICKER_PLAYER = PlayerTurn.PLAYER_ONE;
    private static final PlayerTurn DEFAULT_STARTING_GAME_PLAYER_TURN = PlayerTurn.PLAYER_ONE;
    private static final GameStatus DEFAULT_STARTING_GAME_STATUS_TURN = GameStatus.UNINITIALIZED;

    private final List<Pair<Hero, Boolean>> heroPool;
    private final List<Hero> team1;
    private final List<Hero> team2;
    private PlayerTurn pickerPlayerTurn;
    private PlayerTurn gamePlayerTurn;
    private final GameStatus gameStatus;
    private int teamSize;
    private int pickerSelectionPosition;
    private Optional<Pair<Integer, Integer>> gameSelectionPosition;
    private Pair<Integer, Integer> gameCursorPosition;
    private ModelStatus modelStatus;
    private Map<Pair<Integer, Integer>, TerrainType> arenaMap;

    public ModelImpl() {
        this(Collections.emptyList(), DEFAULT_TEAM_SIZE, DEFAULT_STARTING_PICKER_PLAYER,
                DEFAULT_STARTING_GAME_PLAYER_TURN, DEFAULT_STARTING_GAME_STATUS_TURN,
                DEFAULT_STARTING_PICKER_SELECTION_POSITION);
    }

    public ModelImpl(final Collection<Hero> heroPool, final int teamSize, final PlayerTurn startingPickerPlayerTurn,
            final PlayerTurn startingGamePlayerTurn, final GameStatus startingGameStatus, final int startingPosition) {
        this.team1 = new ArrayList<>();
        this.team2 = new ArrayList<>();
        this.heroPool = new ArrayList<>();
        heroPool.stream().forEach(h -> this.addHeroToPool(h));
        this.teamSize = teamSize > 0 ? teamSize : DEFAULT_TEAM_SIZE;
        this.pickerPlayerTurn = startingPickerPlayerTurn;
        this.gamePlayerTurn = startingGamePlayerTurn;
        this.gameStatus = startingGameStatus;
        this.pickerSelectionPosition = startingPosition >= 0 ? startingPosition
                : DEFAULT_STARTING_PICKER_SELECTION_POSITION;
        this.gameCursorPosition = new Pair<>(0, 0);
        this.gameSelectionPosition = Optional.empty();
        this.modelStatus = ModelStatus.ACTIVE;
        this.arenaMap = new HashMap<>();
    }

    /**
     * Adds an hero to the pool.
     * 
     * @param hero
     *            the hero to add
     */
    private void addHeroToPool(final Hero hero) {
        this.heroPool.add(new Pair<>(Objects.requireNonNull(hero), true));
    }

    @Override
    public void startPicker() {
    }

    @Override
    public void startGame() {
        this.setTeamPositions();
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
    public boolean isTeamOneFull() {
        return this.team1.size() == this.teamSize;
    }

    @Override
    public boolean isTeamTwoFull() {
        return this.team2.size() == this.teamSize;
    }

    @Override
    public void addToTeamOne(final Hero hero) throws TeamAlreadyFullException, MismatchedPlayerTurnException {
        if (this.pickerPlayerTurn != PlayerTurn.PLAYER_ONE) {
            throw new MismatchedPlayerTurnException();
        }
        if (team1.size() < teamSize) {
            this.team1.add(Objects.requireNonNull(hero));
            this.heroPool.set(this.pickerSelectionPosition, new Pair<Hero, Boolean>(hero, false));
        } else {
            throw new TeamAlreadyFullException();
        }
    }

    @Override
    public void addToTeamTwo(final Hero hero) throws TeamAlreadyFullException, MismatchedPlayerTurnException {
        if (this.pickerPlayerTurn != PlayerTurn.PLAYER_TWO) {
            throw new MismatchedPlayerTurnException();
        }
        if (team2.size() < teamSize) {
            this.team2.add(Objects.requireNonNull(hero));
            this.heroPool.set(this.pickerSelectionPosition, new Pair<Hero, Boolean>(hero, false));
        } else {
            throw new TeamAlreadyFullException();
        }
    }

    @Override
    public void removeFromTeamOne(final Hero hero) throws MismatchedPlayerTurnException {
        if (this.pickerPlayerTurn != PlayerTurn.PLAYER_ONE) {
            throw new MismatchedPlayerTurnException();
        }
        this.team1.remove(hero);
        this.heroPool.set(this.pickerSelectionPosition, new Pair<Hero, Boolean>(hero, true));
    }

    @Override
    public void removeFromTeamTwo(final Hero hero) throws MismatchedPlayerTurnException {
        if (this.pickerPlayerTurn != PlayerTurn.PLAYER_TWO) {
            throw new MismatchedPlayerTurnException();
        }
        this.team2.remove(hero);
        this.heroPool.set(this.pickerSelectionPosition, new Pair<Hero, Boolean>(hero, true));
    }

    @Override
    public List<Pair<Hero, Boolean>> getHeroPool() {
        return ImmutableList.copyOf(this.heroPool);
    }

    @Override
    public void setHeroPool(final Collection<Hero> heroPool) {
        this.heroPool.clear();
        heroPool.stream().forEach(h -> addHeroToPool(h));
    }

    @Override
    public void changePickerTurn() {
        this.pickerPlayerTurn = this.pickerPlayerTurn == PlayerTurn.PLAYER_ONE ? PlayerTurn.PLAYER_TWO
                : PlayerTurn.PLAYER_ONE;
    }

    @Override
    public PlayerTurn getPickerPlayerTurn() {
        return this.pickerPlayerTurn;
    }

    @Override
    public void changeGameTurn() {
        this.gamePlayerTurn = this.gamePlayerTurn == PlayerTurn.PLAYER_ONE ? PlayerTurn.PLAYER_TWO
                : PlayerTurn.PLAYER_ONE;
        this.energizeAllTeam(this.gamePlayerTurn == PlayerTurn.PLAYER_ONE ? this.team1 : this.team2);
    }

    @Override
    public PlayerTurn getGamePlayerTurn() {
        return this.gamePlayerTurn;
    }

    @Override
    public ModelStatus getModelStatus() {
        return this.modelStatus;
    }

    @Override
    public Map<Pair<Integer, Integer>, TerrainType> getArenaMap() {
        return new HashMap<>(this.arenaMap);
    }

    @Override
    public void setTeamSize(final int teamSize) {
        this.teamSize = teamSize;
    }

    @Override
    public void generateArenaMap(final List<TerrainType> arenaMap, final int height, final int width) {
        int i = 0;
        int j = 0;
        for (final var tt : arenaMap) {
            this.arenaMap.put(new Pair<>(i, j), tt);
            j++;
            if (j == width) {
                i++;
                j = 0;
            }
        }
    }

    @Override
    public void setPickerSelection(final int index) {
        this.pickerSelectionPosition = index;
    }

    @Override
    public ActionPerformed selectPickerSelection() throws TeamAlreadyFullException, MismatchedPlayerTurnException {
        final Pair<Hero, Boolean> p = this.heroPool.get(this.pickerSelectionPosition);
        final boolean isPickable = p.getValue();
        final Hero selectedHero = p.getKey();
        if (isPickable) {
            if (this.pickerPlayerTurn == PlayerTurn.PLAYER_ONE) {
                this.addToTeamOne(selectedHero);
                return ActionPerformed.ADD_TO_TEAM_ONE;
            } else {
                this.addToTeamTwo(selectedHero);
                return ActionPerformed.ADD_TO_TEAM_TWO;
            }
        } else {
            if (this.team1.contains(selectedHero)) {
                this.removeFromTeamOne(selectedHero);
                return ActionPerformed.REMOVE_FROM_TEAM_ONE;
            } else {
                this.removeFromTeamTwo(selectedHero);
                return ActionPerformed.REMOVE_FROM_TEAM_TWO;
            }
        }
    }

    @Override
    public int getPickerSelectionPosition() {
        return this.pickerSelectionPosition;
    }

    @Override
    public List<String> getPickerSelectionInfo() {
        return this.heroPool.get(this.pickerSelectionPosition).getKey().getInfo();
    }

    @Override
    public void setGameCursorPosition(final Pair<Integer, Integer> newPosition) {
        this.gameCursorPosition = newPosition;
    }

    @Override
    public void setGameSelectionPosition(final Pair<Integer, Integer> newPosition) {
        this.gameSelectionPosition = Optional.ofNullable(newPosition);
    }

    @Override
    public Optional<Pair<Integer, Integer>> getGameSelectionPosition() {
        return this.gameSelectionPosition;
    }

    @Override
    public Pair<Integer, Integer> getGameCursorSelectionPosition() {
        return this.gameCursorPosition;
    }

    @Override
    public ActionPerformed selectGameCursorSelection() {
        final Optional<Entity> selectedEntity = this.getAliveEntities().stream()
                .filter(e -> e.getPosition().equals(this.gameCursorPosition)).findFirst();
        if (selectedEntity.isPresent()) {
            if (this.gameSelectionPosition.isPresent()) {
                if (this.canBeFought(selectedEntity.get().getPosition())) {
                    selectedEntity.get()
                            .loseHP(this.getAliveEntities().stream()
                                    .filter(e -> e.getPosition().equals(this.gameSelectionPosition.get())).findFirst()
                                    .get().getAttack());
                    selectedEntity.get().setAttackStatus(AttackStatus.EXHAUSTED);
                    if (this.isTeamExhausted(this.gamePlayerTurn == PlayerTurn.PLAYER_ONE ? this.team1 : this.team2)) {
                        this.changeGameTurn();
                    }
                    return ActionPerformed.ATTACKED_ENTITY;
                } else {
                    this.gameSelectionPosition = Optional.empty();
                    return ActionPerformed.DESELECT_ENTITY;
                }
            } else {
                final boolean isPickable = this.gamePlayerTurn == PlayerTurn.PLAYER_ONE
                        ? this.team1.contains(selectedEntity.get())
                        : this.team2.contains(selectedEntity.get());
                if (isPickable) {
                    this.setGameSelectionPosition(selectedEntity.get().getPosition());
                    return ActionPerformed.SELECT_ENTITY;
                }
            }
        } else {
            if (this.gameSelectionPosition.isPresent()) {
                if (this.canBeMovedTo(this.gameSelectionPosition.get())) {
                    this.getAliveEntities().stream()
                            .filter(e -> e.getPosition().equals(this.gameSelectionPosition.get())).findFirst().get()
                            .move(this.gameCursorPosition);
                    selectedEntity.get().setMovementStatus(MovementStatus.EXHAUSTED);
                    if (this.isTeamExhausted(this.gamePlayerTurn == PlayerTurn.PLAYER_ONE ? this.team1 : this.team2)) {
                        this.changeGameTurn();
                    }
                    return ActionPerformed.MOVE_ENTITY;
                } else {
                    this.gameSelectionPosition = Optional.empty();
                    return ActionPerformed.DESELECT_ENTITY;
                }
            }
        }
        return ActionPerformed.NONE;
    }

    @Override
    public List<String> getGameSelectionInfo() {
        return this.getAliveEntities().stream().filter(e -> e.getPosition().equals(this.gameSelectionPosition.get()))
                .findFirst().get().getInfo();
    }

    @Override
    public List<Pair<Integer, Integer>> getGameSelectionAttackCandidates() {
        return null;
    }

    @Override
    public List<Pair<Integer, Integer>> getGameSelectionMovementCandidates() {
        return null;
    }

    @Override
    public List<String> getGameCursorSelectionInfo() {
        return this.getAliveEntities().stream().filter(e -> e.getPosition().equals(this.gameCursorPosition)).findFirst()
                .get().getInfo();
    }

    @Override
    public List<Pair<Integer, Integer>> getGameCursorSelectionAttackCandidates() {
        return null;
    }

    @Override
    public List<Pair<Integer, Integer>> getGameCursorSelectionMovementCandidates() {
        return null;
    }

    @Override
    public List<Entity> getAliveEntities() {
        return new ArrayList<>(Stream.concat(this.team1.stream(), this.team2.stream()).collect(Collectors.toList()));
    }

    @Override
    public GameStatus getGameStatus() {
        return this.gameStatus;
    }

    private void setTeamPositions() {
        int i = 0;
        int j = 0;
        for (final Hero h : this.team1) {
            if (h.getAttackType() != AttackType.BOW) {
                h.move(new Pair<>(1, i));
                i++;
            } else {
                h.move(new Pair<>(0, j));
                j++;
            }
        }
        i = 0;
        j = 0;
        for (final Hero h : this.team2) {
            if (h.getAttackType() != AttackType.BOW) {
                h.move(new Pair<>(DEFAULT_MAP_HEIGTH - 2, i));
                i++;
            } else {
                h.move(new Pair<>(DEFAULT_MAP_HEIGTH - 1, j));
                j++;
            }
        }
    }

    private boolean canBeFought(final Pair<Integer, Integer> pos) {
        return pos != null ? true : true;
    }

    private boolean canBeMovedTo(final Pair<Integer, Integer> pos) {
        return pos != null ? true : true;
    }

    private List<Hero> getAliveMembersInTeam(final List<Hero> team) {
        return team.stream().filter(h -> h.getStatus().equals(EntityStatus.ALIVE)).collect(Collectors.toList());
    }

    private boolean isTeamExhausted(final List<Hero> team) {
        final List<Hero> aliveMembers = this.getAliveMembersInTeam(team);
        return aliveMembers.stream()
                .filter(h -> h.getAttackStatus().equals(AttackStatus.EXHAUSTED)
                        && h.getMovementStatus().equals(MovementStatus.EXHAUSTED))
                .count() == getAliveMembersInTeam(team).size();
    }

    private void energizeAllTeam(final List<Hero> team) {
        getAliveMembersInTeam(team).stream().forEach(Entity::energize);
    }
}
