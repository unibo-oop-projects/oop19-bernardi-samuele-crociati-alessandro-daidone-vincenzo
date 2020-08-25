package controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import javafx.util.Pair;
import model.Model;
import model.ModelImpl;
import model.entities.AttackType;
import model.entities.Entities;
import model.entities.Entity;
import model.entities.Hero;
import model.entities.MovementType;
import model.entities.Obstacle;
import model.utilities.ActionPerformed;
import model.utilities.TerrainType;
import model.utilities.exceptions.MismatchedPlayerTurnException;
import model.utilities.exceptions.TeamAlreadyFullException;
import uicontrollers.BattleController;
import uicontrollers.HeroPickerController;
import view.View;

public final class ControllerImpl implements Controller {
    private View v;
    private Model m;

    @Override
    public void loadModel() {
        this.m = new ModelImpl();
    }

    @Override
    public void loadMapNames() {
        final List<String> mapNames = new ArrayList<>();
        /* Leggo Tutti i Nomi delle Mappe da resources/maps/definitions */
        final File folder = new File("src/resources/maps/definitions");
        final File[] listOfMaps = folder.listFiles();
        for (int i = 0; i < listOfMaps.length; i++) {
            if (listOfMaps[i].isFile()) {
                mapNames.add(listOfMaps[i].getName());
            }
        }
        this.v.showPrePickerScreen(mapNames);
    }

    @Override
    public void loadHeroImages() {
        final List<Hero> heroPool = new ArrayList<>();
        final File folder = new File("src/resources/heroes");
        final File[] listOfHeroes = folder.listFiles();
        for (int i = 0; i < listOfHeroes.length; i++) {
            try (BufferedReader reader = new BufferedReader(new FileReader(listOfHeroes[i]))) {
                final StringBuffer sb = new StringBuffer();
                reader.lines().forEach(line -> {
                    sb.append(line);
                });
                final String oneline = sb.toString();
                final String[] arrayString = oneline.split("\\s+");
                String[] stat = new String[3];
                int j = 0;
                for (final String s : arrayString) {
                    if (s.matches(".*\\d.*")) {
                        stat[j] = s;
                        j++;
                    }
                }
                heroPool.add(new Hero(arrayString[1], Integer.parseInt(stat[1]), Integer.parseInt(stat[0]),
                        Integer.parseInt(stat[2]), MovementType.fromInteger(Integer.parseInt(stat[stat.length - 2])),
                        AttackType.fromInteger(Integer.parseInt(stat[stat.length - 1])), new Pair<>(0, 0)));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        /*
         * for (int i = 0; i < listOfHeroes.length; i++) { try (BufferedReader reader =
         * new BufferedReader(new FileReader(listOfHeroes[i]))) {
         * 
         * final StringBuffer sb = new StringBuffer();
         * 
         * reader.lines().forEach(line -> { sb.append(line); });
         * 
         * final String oneline = sb.toString(); final String[] arrayString =
         * oneline.split("\\s+"); String[] stat = new String[3]; int j = 0; for (final
         * String s : arrayString) { if (s.matches(".*\\d.*")) { stat[j] = s; j++; } }
         * 
         * //A SCOPO DI DEBUG PER CONTROLLARE CONTENUTO DEGLI ARRAY
         * System.out.println(Arrays.toString(stat));
         * System.out.println(Arrays.toString(arrayString)); //MOV
         * arrayString[arrayString.length - 3]; //ATK arrayString[arrayString.length -
         * 1]; MovementType.NONE.NONE.NONE.name();
         * 
         * heroPool.add(new Hero(arrayString[1], Integer.parseInt(stat[1]),
         * Integer.parseInt(stat[0]), Integer.parseInt(stat[2]), MovementType.FEET,
         * AttackType.BOW, new Pair<>(0, 0))); } catch (IOException e) {
         * e.printStackTrace(); } }
         * 
         * heroPool.add(createDummyWarrior()); heroPool.add(createDummyMage());
         * heroPool.add(createDummyMage()); heroPool.add(createDummyMage());
         * heroPool.add(createDummyMage()); heroPool.add(createDummyMage());
         * heroPool.add(createDummyMage()); heroPool.add(createDummyMage());
         * heroPool.add(createDummyMage()); heroPool.add(createDummyMage());
         * heroPool.add(createDummyMage()); heroPool.add(createDummyMage());
         * heroPool.add(createDummyMage());
         */
          for (int i = 0; i < listOfHeroes.length; i++) {
              try (BufferedReader reader = new BufferedReader(new FileReader(listOfHeroes[i]))) {
                  final StringBuffer sb = new StringBuffer();
                  reader.lines().forEach(line -> { sb.append(line); });
                  final String oneline = sb.toString(); 
                  final String[] arrayString = oneline.split("\\s+"); 
                  String[] stat = new String[3];
                  int j = 0;
                  for (final String s : arrayString) {
                      if (s.matches(".*\\d.*")) { 
                          stat[j] = s;
                          j++;
                          }
                      }
                  heroPool.add(new Hero(arrayString[1], Integer.parseInt(stat[1]), Integer.parseInt(stat[0]), Integer.parseInt(stat[2]), MovementType.fromInteger(Integer.parseInt(stat[stat.length - 2])), AttackType.fromInteger(Integer.parseInt(stat[stat.length - 1])), new Pair<>(0, 0))); 
              }
              catch (IOException e) {
                  e.printStackTrace();
              }
          }
        this.m.setHeroPool(List.copyOf(heroPool));
        final List<String> heroImages = new ArrayList<>();
        for (final var h : this.m.getHeroPool().stream().map(p -> p.getKey()).collect(Collectors.toList())) {
            heroImages.add(resourceFromName(h.getInfo().get(0)));
        }
        this.v.showPickerScreen(List.copyOf(heroImages), this.m.getPickerPlayerTurn().toString());
    }

    @Override
    public void setTeamSize(final int teamSize) {
        this.m.setTeamSize(teamSize);
    }

    @Override
    public void chooseArenaMap(final String name) {
        int width = 0;
        int height = 0;
        int cells = 0;
        String[] charArray = null;
        final List<TerrainType> arenaMap = new ArrayList<>();
        final File file = new File("/src/main/resources/" + name + ".txt");
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            while (reader.readLine() == null) {
                height = (int) (reader.lines()).count();
                width = (int) (reader.readLine().split(" ")).length;
                cells = height * width;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        try (BufferedReader reader2 = new BufferedReader(new FileReader(file))) {
            final StringBuffer arrayModificabile = new StringBuffer();
            String line;
            while ((line = reader2.readLine()) != null) {
                arrayModificabile.append(line);
                // E E E E E\n M M M M M
            }
            line = arrayModificabile.toString();
            // line.replace("\n", "");
            charArray = line.split(" ");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        for (int i = 0; i < cells; i++) {
            arenaMap.add(TerrainType.EARTH);
            if ("E".equals(charArray[i])) {
                arenaMap.add(TerrainType.EARTH);
            }
            if ("M".equals(charArray[i])) {
                arenaMap.add(TerrainType.MOUNTAIN);
            }
            if ("W".equals(charArray[i])) {
                arenaMap.add(TerrainType.WATER);
            }
            if ("O".equals(charArray[i])) {
                arenaMap.add(TerrainType.EARTH);
                final Obstacle obstacle = new Obstacle("obstacle" + Integer.toString(i), 3, 0, 0,
                        new Pair<>(i, i / height));
                this.m.addObstacle(obstacle);
            }
            if ("T".equals(charArray[i])) {
                arenaMap.add(TerrainType.EARTH);
                final Obstacle obstacle = new Obstacle("obstacle" + Integer.toString(i), 3, 0, 0, new Pair<>(i, i / height));
                this.m.addObstacle(obstacle);
            }
        }
        this.m.generateArenaMap(arenaMap, height, width);
    }

    @Override
    public void startGameLoop() {
        this.v.startView();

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
    public void changePickerPosition(final int row, final int column, final int columnCount,
            final HeroPickerController hpc) {
        this.m.setPickerSelection(row * columnCount + column);
        final List<String> infos = this.m.getPickerSelectionInfo();
        this.v.showPickerSelectionInfo(infos.get(Entities.INFO_NAME_POS), infos.get(Entities.INFO_MAXHP_POS),
                infos.get(Entities.INFO_ATTACK_POS), infos.get(Entities.INFO_DEFENSE_POS),
                infos.get(Entities.INFO_MOVEMENTTYPE_POS), infos.get(Entities.INFO_ATTACKTYPE_POS), hpc);
    }

    private String resourceFromName(final String name) {
        return "/images/" + name.toLowerCase(Locale.ENGLISH) + ".png";
    }

    @Override
    public void updatePool(final HeroPickerController hpc) {
        this.v.updatePickerHeroPool(this.m.getHeroPool().get(this.m.getPickerSelectionPosition()).getValue(),
                this.m.getPickerSelectionPosition(), hpc);
    }

    @Override
    public void pickerSelectionAction(final HeroPickerController hpc, final int identifier) {
        try {
            final ActionPerformed result = this.m.selectPickerSelection();
            switch (result) {
            case ADD_TO_TEAM_ONE:
                this.v.addTeamOne(resourceFromName(this.m.getPickerSelectionInfo().get(0)), identifier, hpc);
                this.m.changePickerTurn();
                this.v.updatePickerTurn(this.m.getPickerPlayerTurn().toString(), hpc);
                this.v.updatePickerHeroPool(this.m.getHeroPool().get(this.m.getPickerSelectionPosition()).getValue(),
                        this.m.getPickerSelectionPosition(), hpc);
                break;
            case ADD_TO_TEAM_TWO:
                this.v.addTeamTwo(resourceFromName(this.m.getPickerSelectionInfo().get(0)), identifier, hpc);
                this.m.changePickerTurn();
                this.v.updatePickerTurn(this.m.getPickerPlayerTurn().toString(), hpc);
                this.v.updatePickerHeroPool(this.m.getHeroPool().get(this.m.getPickerSelectionPosition()).getValue(),
                        this.m.getPickerSelectionPosition(), hpc);
                break;
            case REMOVE_FROM_TEAM_ONE:
                this.v.removeTeamOne(hpc, identifier);
                this.v.updatePickerHeroPool(this.m.getHeroPool().get(this.m.getPickerSelectionPosition()).getValue(),
                        this.m.getPickerSelectionPosition(), hpc);
                break;
            case REMOVE_FROM_TEAM_TWO:
                this.v.removeTeamTwo(hpc, identifier);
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

    @Override
    public void pickerSelectionInfo(final HeroPickerController hpc) {
        final List<String> heroInfo = this.m.getPickerSelectionInfo();
        this.v.showPickerSelectionInfo(heroInfo.get(Entities.INFO_NAME_POS), heroInfo.get(Entities.INFO_MAXHP_POS),
                heroInfo.get(Entities.INFO_ATTACK_POS), heroInfo.get(Entities.INFO_DEFENSE_POS),
                heroInfo.get(Entities.INFO_MOVEMENTTYPE_POS), heroInfo.get(Entities.INFO_ATTACKTYPE_POS), hpc);
    }

    @Override
    public void loadBattleScene() {
        // this.v.showGameScreen();
    }

    @Override
    public void loadBattleMap(final BattleController bc) {
        final Map<Pair<Integer, Integer>, String> arenaMap = this.m.getArenaMap().entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, e -> resourceFromName(e.getValue().toString())));
        this.m.startGame();
        this.v.drawArenaTerrain(arenaMap, bc);
        final Map<Pair<Integer, Integer>, String> aliveEntities = new HashMap<>();
        for (final Entity e : this.m.getAliveEntities()) {
            aliveEntities.put(e.getPosition(), this.resourceFromName(e.getInfo().get(Entities.INFO_NAME_POS)));
        }
        this.v.drawAliveEntities(aliveEntities, bc);
    }

    @Override
    public void battleSelectionInfo(final BattleController bc) {
        final List<String> heroInfo = this.m.getGameSelectionInfo();
        this.v.showGameSelectionInfo(heroInfo.get(Entities.INFO_NAME_POS), heroInfo.get(Entities.INFO_MAXHP_POS),
                heroInfo.get(Entities.INFO_CURRENTHP_POS), heroInfo.get(Entities.INFO_ATTACK_POS),
                heroInfo.get(Entities.INFO_DEFENSE_POS), heroInfo.get(Entities.INFO_MOVEMENTTYPE_POS),
                heroInfo.get(Entities.INFO_ATTACKTYPE_POS), heroInfo.get(Entities.INFO_ATTACKSTATUS_POS),
                heroInfo.get(Entities.INFO_MOVEMENTSTATUS_POS), bc);
    }

    @Override
    public void battleCursorInfo(final BattleController bc) {
        final List<String> heroInfo = this.m.getGameCursorSelectionInfo();
        if (!Objects.isNull(heroInfo)) {
            if (!heroInfo.isEmpty()) {
                this.v.showGameCursorInfo(heroInfo.get(Entities.INFO_NAME_POS), heroInfo.get(Entities.INFO_MAXHP_POS),
                        heroInfo.get(Entities.INFO_CURRENTHP_POS), heroInfo.get(Entities.INFO_ATTACK_POS),
                        heroInfo.get(Entities.INFO_DEFENSE_POS), heroInfo.get(Entities.INFO_MOVEMENTTYPE_POS),
                        heroInfo.get(Entities.INFO_ATTACKTYPE_POS), heroInfo.get(Entities.INFO_ATTACKSTATUS_POS),
                        heroInfo.get(Entities.INFO_MOVEMENTSTATUS_POS), bc);
                this.v.showCursorSelectionMovementCandidates(this.m.getGameCursorSelectionMovementCandidates(), bc);
                this.v.showCursorSelectionAttackCandidates(this.m.getGameCursorSelectionAttackCandidates(), bc);
            }

        } else {
            this.v.showGameCursorInfo("", "", "", "", "", "", "", "", "", bc);
        }
    }

    @Override
    public void changeGameCursorPosition(final int row, final int column, final BattleController bc) {
        this.m.setGameCursorPosition(new Pair<>(row, column));
        this.battleCursorInfo(bc);
    }

    @Override
    public void gameSelectionAction(final BattleController bc, final String identifier) {
        final ActionPerformed result = this.m.selectGameCursorSelection();
        switch (result) {
        case SELECT_ENTITY:
            final List<String> heroInfoSelect = this.m.getGameSelectionInfo();
            this.v.showGameSelectionInfo(heroInfoSelect.get(Entities.INFO_NAME_POS),
                    heroInfoSelect.get(Entities.INFO_MAXHP_POS), heroInfoSelect.get(Entities.INFO_CURRENTHP_POS),
                    heroInfoSelect.get(Entities.INFO_ATTACK_POS), heroInfoSelect.get(Entities.INFO_DEFENSE_POS),
                    heroInfoSelect.get(Entities.INFO_MOVEMENTTYPE_POS),
                    heroInfoSelect.get(Entities.INFO_ATTACKTYPE_POS),
                    heroInfoSelect.get(Entities.INFO_ATTACKSTATUS_POS),
                    heroInfoSelect.get(Entities.INFO_MOVEMENTSTATUS_POS), bc);
            this.v.showSelectionMovementCandidates(this.m.getGameSelectionMovementCandidates(), bc);
            this.v.showSelectionAttackCandidates(this.m.getGameSelectionAttackCandidates(), bc);
            break;
        case UNSELECT_ENTITY:
            final List<String> heroInfoDeselect = this.m.getGameSelectionInfo();
            if (!Objects.isNull(heroInfoDeselect)) {
                if (!heroInfoDeselect.isEmpty()) {
                    this.v.showGameSelectionInfo(heroInfoDeselect.get(Entities.INFO_NAME_POS),
                            heroInfoDeselect.get(Entities.INFO_MAXHP_POS),
                            heroInfoDeselect.get(Entities.INFO_CURRENTHP_POS),
                            heroInfoDeselect.get(Entities.INFO_ATTACK_POS),
                            heroInfoDeselect.get(Entities.INFO_DEFENSE_POS),
                            heroInfoDeselect.get(Entities.INFO_MOVEMENTTYPE_POS),
                            heroInfoDeselect.get(Entities.INFO_ATTACKTYPE_POS),
                            heroInfoDeselect.get(Entities.INFO_ATTACKSTATUS_POS),
                            heroInfoDeselect.get(Entities.INFO_MOVEMENTSTATUS_POS), bc);
                }
            } else {
                this.v.showGameSelectionInfo("", "", "", "", "", "", "", "", "", bc);

            }
            this.v.showSelectionMovementCandidates(this.m.getGameSelectionMovementCandidates(), bc);
            this.v.showSelectionAttackCandidates(this.m.getGameSelectionAttackCandidates(), bc);
            break;
        case MOVE_ENTITY:
            this.v.updateEntityPosition(bc, this.m.getGameCursorSelectionPosition(), this.m.getOldGameSelection());
            final List<String> movedHeroInfo = this.m.getGameSelectionInfo();
            if (!Objects.isNull(movedHeroInfo)) {
                if (!movedHeroInfo.isEmpty()) {
                    this.v.showGameSelectionInfo(movedHeroInfo.get(Entities.INFO_NAME_POS),
                            movedHeroInfo.get(Entities.INFO_MAXHP_POS), movedHeroInfo.get(Entities.INFO_CURRENTHP_POS),
                            movedHeroInfo.get(Entities.INFO_ATTACK_POS), movedHeroInfo.get(Entities.INFO_DEFENSE_POS),
                            movedHeroInfo.get(Entities.INFO_MOVEMENTTYPE_POS),
                            movedHeroInfo.get(Entities.INFO_ATTACKTYPE_POS),
                            movedHeroInfo.get(Entities.INFO_ATTACKSTATUS_POS),
                            movedHeroInfo.get(Entities.INFO_MOVEMENTSTATUS_POS), bc);
                }
            } else {
                this.v.showGameSelectionInfo("", "", "", "", "", "", "", "", "", bc);

            }
            this.v.showSelectionMovementCandidates(this.m.getGameSelectionMovementCandidates(), bc);
            this.v.showSelectionAttackCandidates(this.m.getGameSelectionAttackCandidates(), bc);
            this.v.updateGameTurn(bc, this.m.getGamePlayerTurn().toString());
            break;
        case ATTACK_ENTITY:
            final Map<Pair<Integer, Integer>, String> aliveEntities = new HashMap<>();
            for (final Entity e : this.m.getAliveEntities()) {
                aliveEntities.put(e.getPosition(), this.resourceFromName(e.getInfo().get(Entities.INFO_NAME_POS)));
            }
            this.v.drawAliveEntities(aliveEntities, bc);
            break;
        default:
            break;
        }
    }

    @Override
    public void changeGameTurn(final BattleController bc) {
        this.m.changeGameTurn();
        this.v.updateGameTurn(bc, this.m.getGamePlayerTurn().toString());
    }
}
