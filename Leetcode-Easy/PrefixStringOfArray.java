public class PrefixStringOfArray {
    /**
     * Simulation
     * Time: O(n * L)
     * Space: O(L)
     * where, n = words.length, L = total length of all words (sum of lengths)
     */
    public boolean isPrefixString1(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        for (String str : words) {
            sb.append(str);
            if (s.equals(sb.toString())) {
                return true;
            }
        }

        return false;
    }

    /**
     * Simulation
     * Time: O(min(|s|, L))
     * Space: O(1)
     * where, |s| = length of 's', L = total length of all words (sum of lengths)
     */
    public boolean isPrefixString2(String s, String[] words) {
        int i = 0;
        int n = s.length();
        
        for (String word : words) {
            for (int j = 0; j < word.length(); j++) {
                if (i < n && word.charAt(j) == s.charAt(i)) {
                    ++i;
                } else {
                    // s ended early or the current character does not match
                    return false;
                }
            }

            if (i == n) {
                // The prefix condition is satisfied
                return true;
            }
        }

        // s still has characters left after all words have been traversed
        return false;
    }
}
