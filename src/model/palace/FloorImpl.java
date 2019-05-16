package model.palace;

import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 
 * Implements a Floor of a Palace.
 *
 */
public class FloorImpl implements Floor {

    private static final int WINDOWS_PER_FLOOR = 6;

    private List<Window> windows;

    /**
     * 
     * Floor Builder.
     * 
     */
    public FloorImpl() {
        this.windows = Stream.generate(WindowImpl::new)
                             .limit(WINDOWS_PER_FLOOR)
                             .collect(Collectors.toList());
    }

    /**
     * 
     * @return A random Window.
     * 
     */
    public Window getRandomWindow() {
        return this.windows.get(new Random().nextInt(WINDOWS_PER_FLOOR));
    }

    /**
     * 
     * @return All the windows of this Floor.
     * 
     */
    public List<Window> getWindows() {
        return Collections.unmodifiableList(this.windows);
    }
}
