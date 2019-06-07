package controller;

import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import model.enemy.Enemy;
import model.enemy.Hawk;
import model.enemy.Vase;
import model.entities.EntityPosition;
import model.entities.Position;
import model.entities.Stuntman;
import model.palace.Palace;
import utils.Pair;

/**
 * Builds and maintains entities.
 */
public final class EntityFactory {

    private static final int INIT_FLOOR_STUNTMAN_LOCATED = 1;
    private static final int INIT_WINDOW_STUNTMAN_LOCATED = 3;
    private static final int SIGHT_FLOOR = 12;
    private static final int WINDOWS_PER_FLOOR = 6;
    private static final double SCREEN_X_RATIO = 0.4;
    private static final double STANDARD_WIDTH = Toolkit.getDefaultToolkit().getScreenSize().getWidth() / 12.5;
    private static final double STANDARD_HEIGHT = Toolkit.getDefaultToolkit().getScreenSize().getHeight() / 11;
    private final EntityFactoryObserver factoryObserver;
    private Stuntman stuntman;
    private Palace palace;
    private List<Enemy> hawks = new ArrayList<>();
    private List<Enemy> vases = new ArrayList<>();

    /**
     * Instantiate the factory controller and the entities.
     */
    public EntityFactory() {
        this.factoryObserver = new EntityFactoryController();
        this.palace();
        this.hawk();
        this.vase();
        this.stuntman();
    }

    /**
     * Initialize the Palace.
     */
    public void palace() {
        this.palace = this.factoryObserver.createPalace(this.createWindowsPosition());
    }

    /**
     * Initialize the Stuntman.
     */
    public void stuntman() {
        this.stuntman = this.factoryObserver.createStuntman(
                new EntityPosition(
                        this.palace.getFloors().get(INIT_FLOOR_STUNTMAN_LOCATED).getWindows()
                                .get(INIT_WINDOW_STUNTMAN_LOCATED).getPosition().getX(),
                        this.palace.getFloors().get(INIT_FLOOR_STUNTMAN_LOCATED).getWindows()
                                .get(INIT_WINDOW_STUNTMAN_LOCATED).getPosition().getY() + STANDARD_HEIGHT / 2),
                new Pair<Double, Double>(STANDARD_WIDTH, STANDARD_HEIGHT));
    }

    /**
     * Add the positions to the windows.
     * 
     * @return The list of position lists.
     */
    private List<List<Position>> createWindowsPosition() {
        List<List<Position>> windowsPosition = new ArrayList<List<Position>>();
        List<Position> tmp = new ArrayList<Position>();
        for (int i = 0; i <= SIGHT_FLOOR; i++) {
            for (int j = 0; j < WINDOWS_PER_FLOOR; j++) {
                tmp.add(new EntityPosition(
                        Toolkit.getDefaultToolkit().getScreenSize().getWidth() * SCREEN_X_RATIO + j * STANDARD_WIDTH
                                + STANDARD_WIDTH / 2,
                        Toolkit.getDefaultToolkit().getScreenSize().getHeight() - i * STANDARD_HEIGHT
                                - STANDARD_HEIGHT / 2));
            }
            windowsPosition.add(new ArrayList<>(tmp));
            tmp.clear();
        }
        return windowsPosition;
    }

    /**
     * @return The Palace.
     */
    public Palace getPalace() {
        return this.palace;
    }

    /**
     * Initialize the Hawk.
     */
    public void hawk() {
        hawks.addAll(Stream.generate(() -> this.factoryObserver.createHawk(new Pair<Double, Double>(STANDARD_WIDTH, STANDARD_HEIGHT))).limit(2).collect(Collectors.toList()));
    }

    /**
     * Initialize the Vase.
     */
    public void vase() {
        vases.add(this.factoryObserver.createVase(new Pair<Double, Double>(STANDARD_WIDTH, STANDARD_HEIGHT / 2)));
        vases.add(this.factoryObserver.createVase(new Pair<Double, Double>(STANDARD_WIDTH * 2, STANDARD_HEIGHT / 2)));
    }


    /**
     * @return The Stuntman.
     */
    public Stuntman getStuntman() {
        return this.stuntman;
    }

    /**
     * @return The list of Hawks.
     */
    public List<Enemy> getHawks() {
        return this.hawks;
    }

    /**
     * @return The list of Vases.
     */
    public List<Enemy> getVases() {
        return this.vases;
    }

}
