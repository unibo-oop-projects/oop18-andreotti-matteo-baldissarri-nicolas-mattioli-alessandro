package controller;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import model.palace.Floor;
import model.palace.Palace;
import model.palace.Window;
import model.palace.Window.StatusOfWindow;

/**
 * 
 * Implements Entity Controller.
 *
 */
public class EntityControllerImpl implements EntityController {


    private List<Window> changedWindows = new ArrayList<Window>();
    private static final int NUM_WINDOWS_TO_CHANGE_STATUS = 5;
    private static final int MAX_WINDOWS_NOT_DEFAULT_STATUS = 4;

    /**
     * 
     * Change the status of all windows in the palace.
     * @param palace The palace on which to change the state of the windows 
     * 
     */
    public void switchPalaceStatus(final Palace palace) {
        int count = 0;
        for (int i = 0; i < NUM_WINDOWS_TO_CHANGE_STATUS; i++) {
            Floor floor = palace.getRandomFloor();
            Iterator<Window> it = floor.getWindows().iterator();
            while (it.hasNext()) {
                Window tmp = it.next();
                if (tmp.getStatus() != StatusOfWindow.OPEN) {
                    count++;
                }
            }
            if (count <= MAX_WINDOWS_NOT_DEFAULT_STATUS - 1) {
                Window win = floor.getRandomWindow();
                if (this.changedWindows.size() == 0 || !this.changedWindows.contains(win)) {
                    win.changeStatus();
                    this.changedWindows.add(win);
                }
            }
            if (count > MAX_WINDOWS_NOT_DEFAULT_STATUS - 1) {
                Window win = floor.getRandomWindow();
                if (!this.changedWindows.contains(win) && win.getStatus() != StatusOfWindow.OPEN) {
                    win.changeStatus();
                    this.changedWindows.add(win);
                }
            }
        }
        this.changedWindows.clear();
    }

    /**
     * Spawn a Hawk that crosses the map.
     */
    public void spawnHawk() {
        // TODO Auto-generated method stub
    }

    /**
     * Spawn a Jar that crosses the map.
     */
    public void spawnJar() {
        // TODO Auto-generated method stub
    }

    /**
     * Spawn a Bonus at a random point on the map.
     */
    public void spawnBonus() {
        // TODO Auto-generated method stub
    }

    /**
     * Hide a Bonus previously spawned.
     */
    public void hideBonus() {
        // TODO Auto-generated method stub
    }
}
