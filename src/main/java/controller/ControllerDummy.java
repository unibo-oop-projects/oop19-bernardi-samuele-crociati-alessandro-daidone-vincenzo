package controller;

import java.util.ArrayList;
import java.util.List;

import javafx.util.Pair;
import model.Model;
import model.ModelImpl;
import model.entities.Hero;
import model.utilities.TerrainType;
import view.View;

public final class ControllerDummy implements Controller {
    private static final int DUMMY_MAP_HEIGHT = 8;
    private static final int DUMMY_MAP_WIDTH = 6;
    private static final String DEFAULT_WARRIOR_IMAGE = "images/warrior.png";
    private static final String DEFAULT_MAGE_IMAGE = "images/mage.png";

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
        final List<String> heroImages = new ArrayList<>();
        heroImages.add(DEFAULT_WARRIOR_IMAGE);
        heroImages.add(DEFAULT_MAGE_IMAGE);
        heroImages.add(DEFAULT_MAGE_IMAGE);
        heroImages.add(DEFAULT_MAGE_IMAGE);
        heroImages.add(DEFAULT_MAGE_IMAGE);
        heroImages.add(DEFAULT_MAGE_IMAGE);
        heroImages.add(DEFAULT_MAGE_IMAGE);
        heroImages.add(DEFAULT_MAGE_IMAGE);
        heroImages.add(DEFAULT_MAGE_IMAGE);
        heroImages.add(DEFAULT_MAGE_IMAGE);
        heroImages.add(DEFAULT_MAGE_IMAGE);
        heroImages.add(DEFAULT_MAGE_IMAGE);
        heroImages.add(DEFAULT_MAGE_IMAGE);
        this.v.showPickerScreen(heroImages);
    }
    
    public void updatePool() {
        final List<Pair<Hero, Boolean>> heroPool = this.m.getHeroPool();
        final List<Pair<String, Boolean>> heroImages = new ArrayList<>();
        for(final var p : heroPool){
            heroImages.add(new Pair<>(p.getKey().getInfo().get(0), p.getValue()));
        }
        this.v.updatePickerHeroPool(heroImages);
    }
}


