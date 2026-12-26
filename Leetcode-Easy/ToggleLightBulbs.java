import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ToggleLightBulbs {
    /**
     * Simulation
     * Time: O(n.k + k.logk)
     * Space: O(1)
     * where, n = len(bulbs), k = max. no. of bulbs on at a time
     */
    public List<Integer> toggleLightBulbs_1(List<Integer> bulbs) {
        List<Integer> onBulbs = new ArrayList<>();

        for (int bulb : bulbs) {
            if (onBulbs.contains(bulb)) { // already on
                onBulbs.remove(Integer.valueOf(bulb)); // turn off
            } else { // off state
                onBulbs.add(bulb); // turn on
            }
        }

        Collections.sort(onBulbs);
        return onBulbs;
    }

    /**
     * Counting
     * Time: O(n + d)
     * Space: O(d)
     * where, n = len(bulbs), d = total light bulbs = 100 (here)
     */
    public List<Integer> toggleLightBulbs_2(List<Integer> bulbs) {
        boolean[] on = new boolean[101];
        List<Integer> ans = new ArrayList<>();
        for (int bulb : bulbs) {
            on[bulb] = !on[bulb];
        }

        for (int i = 1; i <= 100; ++i) {
            if (on[i]) {
                ans.add(i);
            }
        }

        return ans;
    }
}
