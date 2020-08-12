package controller;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import model.Model;
import model.ModelImpl;
import model.entities.AttackType;
import model.entities.Hero;
import model.entities.MovementType;
import model.utilities.ActionPerformed;
import model.utilities.TerrainType;
import model.utilities.exceptions.MismatchedPlayerTurnException;
import model.utilities.exceptions.TeamAlreadyFullException;
import uicontrollers.HeroPickerController;
import view.View;

public final class ControllerDummy implements Controller {
    private static final int DUMMY_MAP_HEIGHT = 8;
    private static final int DUMMY_MAP_WIDTH = 6;
    private static final String DUMMY_WARRIOR_NAME = "Warrior";
    private static final int DUMMY_WARRIOR_HP = 75;
    private static final int DUMMY_WARRIOR_ATTACK = 6;
    private static final int DUMMY_WARRIOR_DEFENSE = 5;
    private static final String DUMMY_MAGE_NAME = "Mage";
    private static final int DUMMY_MAGE_HP = 50;
    private static final int DUMMY_MAGE_ATTACK = 10;
    private static final int DUMMY_MAGE_DEFENSE = 5;

    private static Controller controllerInstance;
    private View v;
    private Model m;

    private ControllerDummy() {
    }

    public static synchronized Controller getInstance() {
        if (ControllerDummy.controllerInstance == null) {
            ControllerDummy.controllerInstance = new ControllerDummy();
        }
        return ControllerDummy.controllerInstance;
    }

    @Override
    public void loadModel() {
        this.m = new ModelImpl();
    }

    @Override
    public void startGameLoop() {
        v.startView();
    }

    @Override
    public void setTeamSize(final int teamSize) {
        this.m.setTeamSize(teamSize);
    }

    @Override
    public void chooseArenaMap(final String name) {
        final List<TerrainType> arenaMap = new ArrayList<>();
        final int height = DUMMY_MAP_HEIGHT;
        final int width = DUMMY_MAP_WIDTH;
        final int cells = height * width;
        for (int i = 0; i < cells; i++) {
            arenaMap.add(TerrainType.EARTH);
        }
        this.m.generateArenaMap(arenaMap, height, width);
    }

    @Override
    public void loadMapNames() {
        final List<String> mapNames = new ArrayList<>();
        mapNames.add("DUMMY");
        mapNames.add("DUMMY2");
        this.v.showPrePickerScreen(mapNames);
    }

    @Override
    public void setView(final View v) {
        this.v = v;
    }

    @Override
    public View getView() {
        return this.v;
    }

    @Override
    public void loadHeroImages() {
        final List<Hero> heroPool = new ArrayList<>();
        heroPool.add(createDummyWarrior());
        heroPool.add(createDummyMage());
        heroPool.add(createDummyMage());
        heroPool.add(createDummyMage());
        heroPool.add(createDummyMage());
        heroPool.add(createDummyMage());
        heroPool.add(createDummyMage());
        heroPool.add(createDummyMage());
        heroPool.add(createDummyMage());
        heroPool.add(createDummyMage());
        heroPool.add(createDummyMage());
        heroPool.add(createDummyMage());
        heroPool.add(createDummyMage());
        this.m.setHeroPool(List.copyOf(heroPool));
        final List<String> heroImages = new ArrayList<>();
        for (final var h : this.m.getHeroPool().stream().map(p -> p.getKey()).collect(Collectors.toList())) {
            heroImages.add(resourceFromName(h.getInfo().get(0)));
        }
        this.v.showPickerScreen(List.copyOf(heroImages), this.m.getPickerPlayerTurn().toString());
    }

    @Override
    public void changePickerPosition(final int row, final int column, final int columnCount) {
        this.m.setPickerSelection(row * columnCount + column);
        final List<String> infos = this.m.getPickerSelectionInfo();
        this.v.showPickerSelectionInfo(infos.get(0), infos.get(1), infos.get(3), infos.get(4), infos.get(7),
                infos.get(8));
        new Hero(DUMMY_WARRIOR_NAME, DUMMY_WARRIOR_HP, DUMMY_WARRIOR_ATTACK, DUMMY_WARRIOR_DEFENSE, MovementType.FEET,
                AttackType.SWORD, new Point(0, 0));
    }

    private String resourceFromName(final String name) {
        return "/images/" + name.toLowerCase(Locale.ENGLISH) + ".png";
    }

    private Hero createDummyMage() {
        return new Hero(DUMMY_MAGE_NAME, DUMMY_MAGE_HP, DUMMY_MAGE_ATTACK, DUMMY_MAGE_DEFENSE, MovementType.FEET,
                AttackType.BOW, new Point(0, 0));
    }

    private Hero createDummyWarrior() {
        return new Hero(DUMMY_WARRIOR_NAME, DUMMY_WARRIOR_HP, DUMMY_WARRIOR_ATTACK, DUMMY_WARRIOR_DEFENSE,
                MovementType.FEET, AttackType.SWORD, new Point(0, 0));
    }

    @Override
    public void updatePool(final HeroPickerController hpc) {
        this.v.updatePickerHeroPool(this.m.getHeroPool().get(this.m.getPickerSelectionPosition()).getValue(),
                this.m.getPickerSelectionPosition(), hpc);
    }

    @Override
    public void updateTeamOne(final HeroPickerController hpc) {
        /*
         * try { this.m.addToTeamOne(this.m.getHeroPool().get(this.m.
         * getPickerSelectionPosition()).getKey()); } catch (TeamAlreadyFullException e)
         * { // TODO Auto-generated catch block e.printStackTrace(); } catch
         * (MismatchedPlayerTurnException e) { // TODO Auto-generated catch block
         * e.printStackTrace(); } List<Hero> team1List = new ArrayList<>(); team1List =
         * this.m.getTeamOne();
         */
    }

    @Override
    public void pickerSelectionAction(final HeroPickerController hpc) {
        try {
            final ActionPerformed result = this.m.selectPickerSelection();
            switch (result) {
            case ADD_TO_TEAM_ONE:
                this.v.addTeamOne(resourceFromName(this.m.getPickerSelectionInfo().get(0)), hpc);
                this.m.changePickerTurn();
                this.v.updatePickerTurn(this.m.getPickerPlayerTurn().toString(), hpc);
                this.v.updatePickerHeroPool(this.m.getHeroPool().get(this.m.getPickerSelectionPosition()).getValue(),
                        this.m.getPickerSelectionPosition(), hpc);
                break;
            case ADD_TO_TEAM_TWO:
                this.v.addTeamTwo(resourceFromName(this.m.getPickerSelectionInfo().get(0)), hpc);
                this.m.changePickerTurn();
                this.v.updatePickerTurn(this.m.getPickerPlayerTurn().toString(), hpc);
                this.v.updatePickerHeroPool(this.m.getHeroPool().get(this.m.getPickerSelectionPosition()).getValue(),
                        this.m.getPickerSelectionPosition(), hpc);
                break;
            case REMOVE_FROM_TEAM_ONE:
                this.v.removeTeamOne(hpc);
                this.v.updatePickerHeroPool(this.m.getHeroPool().get(this.m.getPickerSelectionPosition()).getValue(),
                        this.m.getPickerSelectionPosition(), hpc);
                break;
            case REMOVE_FROM_TEAM_TWO:
                this.v.removeTeamTwo(hpc);
                this.v.updatePickerHeroPool(this.m.getHeroPool().get(this.m.getPickerSelectionPosition()).getValue(),
                        this.m.getPickerSelectionPosition(), hpc);
                break;
            default:
                break;
            }
        } catch (TeamAlreadyFullException e) {
            System.out.println("Team already full.");
            e.printStackTrace();
        } catch (MismatchedPlayerTurnException e) {
            System.out.println("Mismatched player turn.");
            e.printStackTrace();
        }
    }
}
