package controller;

import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import model.bonus.LifeBonus;
import model.bonus.ScoreBonus;
import model.enemy.Enemy;
import model.enemy.Hawk;
import model.enemy.Vase;
import model.entities.Position;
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

    private List<Window> changedWindows = new ArrayList<>();
    private static final int NUM_WINDOWS_TO_CHANGE_STATUS = 5;
    private static final int MAX_WINDOWS_NOT_DEFAULT_STATUS = 4;
    private static final int DIFFICULTY = 8;
    private static final int VISIBLE_FLOOR = 11;
    private static final int SPAWN_RANGE = 5;
    private static final double SCREEN_HEIGHT = Toolkit.getDefaultToolkit().getScreenSize().getHeight();
    private static final int SECONDS = 90;
    private int loop = 0;
    private boolean isHawkCallable = false;
    private boolean isVaseCallable = false;

    /**
     * 
     * Change the status of all windows in the palace.
     * 
     * @param palace The palace on which to change the state of the windows
     * 
     */
    public void switchPalaceStatus(final Palace palace) {
        int count = 0;
        loop++;
        if (loop % SECONDS == 0) {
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
    }

    /**
     * 
     * Spawn a Hawk that crosses the map.
     * 
     * @param hawks The list of Hawks.
     * 
     */
    public void spawnHawk(final List<Enemy> hawks) {
        Random r = new Random();
        boolean isHawkNullPosition = false;
        if (loop % SECONDS == 0 || isHawkCallable) {
            isHawkCallable = true;
            if (r.nextInt(DIFFICULTY) == r.nextInt(DIFFICULTY)) {
                Iterator<Enemy> it = hawks.iterator();
                while (it.hasNext() && !isHawkNullPosition) {
                    Enemy tmp = it.next();
                    if (!tmp.isInGame()) {
                        int casualSpan = (int) (SCREEN_HEIGHT / VISIBLE_FLOOR)
                                * (r.nextInt(SPAWN_RANGE) + (SPAWN_RANGE - 2));
                        tmp.setPosition(new Position(-tmp.getWidth(), casualSpan));
                        tmp.setInGame(true);
                        isHawkNullPosition = true;
                    }
                }
                isHawkCallable = false;
            }
        }
        updateEnemy(hawks);
    }

    /**
     * 
     * Spawn a Jar that crosses the map.
     * 
     * @param palace The palace on which to change the state of the windows.
     * @param vases  The list of Vase.
     * 
     */
    public void spawnVase(final Palace palace, final List<Enemy> vases) {
        double x = (palace.getFloors().get(0).getWindows().get(1).getPosition().getX()
                - palace.getFloors().get(0).getWindows().get(0).getPosition().getX());
        Random r = new Random();
        Window window;
        if (loop % SECONDS == 0 || isVaseCallable) {
            isVaseCallable = true;
            if (r.nextInt(DIFFICULTY) == r.nextInt(DIFFICULTY) && !vases.get(0).isInGame()) {
                window = palace.getRandomFloor().getRandomWindow();
                isVaseCallable = false;
                vases.get(0).setPosition(new Position(window.getPosition().getX() - (vases.get(0).getWidth() / 2),
                        -vases.get(0).getHeight()));
                vases.get(0).setInGame(true);
            }
            if (r.nextInt(DIFFICULTY * 2) == r.nextInt(DIFFICULTY * 2) && !vases.get(1).isInGame()) {
                window = palace.getRandomFloor().getRandomWindow();
                isVaseCallable = false;
                vases.get(1)
                        .setPosition(new Position(window.getPosition().getX() - (x / 2), -vases.get(1).getHeight()));
                vases.get(1).setInGame(true);
            }
        }
        updateEnemy(vases);
    }

    private void updateEnemy(final List<Enemy> e) {
        Iterator<Enemy> it = e.iterator();
        while (it.hasNext()) {
            Enemy enemy = it.next();
            if (enemy.isInGame()) {
                if (enemy instanceof Hawk) {
                    enemy.moveRight();
                } else if (enemy instanceof Vase) {
                    enemy.moveDown();
                }
            }
        }
    }

    /**
     * Spawn a Bonus at a random point on the map.
     * 
     * @param bonus The list of LifeBonus.
     */
    public void spawnLifeBonus(final List<LifeBonus> bonus) {
        Random r = new Random();
        boolean spawned = false;
        if (r.nextInt(DIFFICULTY) == r.nextInt(DIFFICULTY)) {
            Iterator<LifeBonus> it = bonus.iterator();
            while (it.hasNext() || !spawned) {
                LifeBonus lb = it.next();
                if (!lb.isInGame()) {
                    lb.setInGame(true);
                    spawned = true;
                }
            }
        }
        updateLifeBonus(bonus);
    }

    /**
     * Update Bonus previously spawned.
     * 
     * @param lifeBonus The list of LifeBonus.
     */
    public void updateLifeBonus(final List<LifeBonus> lifeBonus) {
        Iterator<LifeBonus> it = lifeBonus.iterator();
        while (it.hasNext()) {
            LifeBonus lb = it.next();
            if (lb.isInGame()) {
                lb.moveDown();
            }
        }
    }

    /**
     * Spawn a Bonus at a random point on the map.
     * 
     * @param bonus The list of ScoreBonus.
     */
    public void spawnScoreBonus(final List<ScoreBonus> bonus) {
        Random r = new Random();
        boolean spawned = false;
        if (r.nextInt(DIFFICULTY) == r.nextInt(DIFFICULTY)) {
            Iterator<ScoreBonus> it = bonus.iterator();
            while (it.hasNext() || !spawned) {
                ScoreBonus sb = it.next();
                if (!sb.isInGame()) {
                    sb.setInGame(true);
                    spawned = true;
                }
            }
        }
        updateScoreBonus(bonus);
    }

    /**
     * Update Bonus previously spawned.
     * 
     * @param scoreBonus The list of ScoreBonus.
     */
    public void updateScoreBonus(final List<ScoreBonus> scoreBonus) {
        Iterator<ScoreBonus> it = scoreBonus.iterator();
        while (it.hasNext()) {
            ScoreBonus sb = it.next();
            if (sb.isInGame()) {
                sb.moveDown();
            }
        }
    }
}
