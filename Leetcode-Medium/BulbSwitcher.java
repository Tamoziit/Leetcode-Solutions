public class BulbSwitcher {
    /**
     * Simulation
     * Time: O(N^2)
     * Space: O(N)
     */
    public int bulbSwitch_1(int n) {
        int[] bulbs = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (j % i == 0) {
                    bulbs[j] = bulbs[j] == 0 ? 1 : 0;
                }
            }
        }

        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (bulbs[i] == 1) {
                count++;
            }
        }

        return count;
    }

    /**
     * Maths
     * Time: O(1)
     * Space: O(1)
     */
    public int bulbSwitch_2(int n) {
        return (int) Math.sqrt(n);
    }
}
