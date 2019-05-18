package controller;

import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import model.entities.EntityPosition;
import model.entities.Position;
import model.entities.Stuntman;
import model.palace.Palace;
import model.palace.PalaceImpl;
import utils.Pair;

/**
 * 
 * Builds and maintains entities.
 * 
 */
public class EntityFactory {

    private static final int NUM_FLOOR = 11;
    private static final int NUM_WINDOWS = 6;
    private static final double PALACE_POSITION = 0.4;
    private static final double PROPORTION_WINDOWS_WIDTH = 12.5;
    private static final double PROPORTION_WINDOWS_HEIGHT = 11;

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
     * @return The Stuntman
     * 
     */
    public Stuntman getStuntman() {
        return this.stuntman;
    }

    /**
     * 
     * Initialize the Palace.
     * 
     */
    public void palace() {
        this.palace = new PalaceImpl(addWindowsPosition());
    }

    /**
     * 
     * @return The Palace.
     * 
     */
    public Palace getPalace() {
        return this.palace;
    }

    /**
     * 
     * Add the positions to the windows.
     * @return The list of position lists.
     * 
     */
    private List<List<Position>> addWindowsPosition() {
        List<List<Position>> windowsPosition = new ArrayList<List<Position>>();
        List<Position> tmp = new ArrayList<Position>();
        for (int i = 0; i <= NUM_FLOOR; i++) {
            for (int j = 0; j < NUM_WINDOWS; j++) {
                tmp.add(new EntityPosition(
                        Toolkit.getDefaultToolkit().getScreenSize().getWidth() * PALACE_POSITION
                                + j * (Toolkit.getDefaultToolkit().getScreenSize().getWidth() / PROPORTION_WINDOWS_WIDTH),
                        Toolkit.getDefaultToolkit().getScreenSize().getHeight()
                                - i * (Toolkit.getDefaultToolkit().getScreenSize().getHeight() / PROPORTION_WINDOWS_HEIGHT)));
            }
            windowsPosition.add(new ArrayList<>(tmp));
            tmp.clear();
        }
        return Collections.unmodifiableList(windowsPosition);
    }
}
