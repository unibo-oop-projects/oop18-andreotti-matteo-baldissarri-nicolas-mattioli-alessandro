package controller;

import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import model.entities.EntityPosition;
import model.entities.Position;
import model.entities.Stuntman;
import model.palace.Palace;
import utils.Pair;

/**
 * 
 * Builds and maintains entities.
 * 
 */
public final class EntityFactory {

    private static final int SIGHT_FLOOR = 11;
    private static final int WINDOWS_PER_FLOOR = 6;
    private static final double SCREEN_X_RATIO = 0.4;
    private static final double WINDOWS_WIDTH = Toolkit.getDefaultToolkit().getScreenSize().getWidth() / 12.5;
    private static final double WINDOWS_HEIGHT = Toolkit.getDefaultToolkit().getScreenSize().getHeight() / 11;
    private final EntityFactoryObserver factoryObserver;
    private Stuntman stuntman;
    private Palace palace;

    /**
     * 
     * Instantiate the factory controller.
     * 
     */
    public EntityFactory() {
        this.factoryObserver = new EntityFactoryController();
    }

    /**
     * 
     * Initialize the Stuntman.
     * 
     * @param initPos The stuntman's initial position
     * @param shift   The displacement size of the Stuntman
     * 
     */
    public void stuntman(final EntityPosition initPos, final Pair<Double, Double> shift) {
        this.stuntman = this.factoryObserver.createStuntman(initPos, shift);
    }

    /**
     * 
     * Initialize the Palace.
     * 
     */
    public void palace() {
        this.palace = this.factoryObserver.createPalace(this.createWindowsPosition());
    }

    /**
     * 
     * Add the positions to the windows.
     * 
     * @return The list of position lists.
     * 
     */
    private List<List<Position>> createWindowsPosition() {
        List<List<Position>> windowsPosition = new ArrayList<List<Position>>();
        List<Position> tmp = new ArrayList<Position>();
        for (int i = 0; i <= SIGHT_FLOOR; i++) {
            for (int j = 0; j < WINDOWS_PER_FLOOR; j++) {
                tmp.add(new EntityPosition(
                        Toolkit.getDefaultToolkit().getScreenSize().getWidth() * SCREEN_X_RATIO + j * WINDOWS_WIDTH,
                        Toolkit.getDefaultToolkit().getScreenSize().getHeight() - i * WINDOWS_HEIGHT));
            }
            windowsPosition.add(new ArrayList<>(tmp));
            tmp.clear();
        }
        return Collections.unmodifiableList(windowsPosition);
    }

    /**
     * 
     * @return The Stuntman
     * 
     */
    public Stuntman getStuntman() {
        return this.stuntman;
    }

    /**
     * 
     * @return The Palace.
     * 
     */
    public Palace getPalace() {
        return this.palace;
    }
}
