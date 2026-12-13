/**
 * Simulation
 * Time: O(N)
 * Space: O(1)
 */
public class ReplaceDigitsWithCharacters {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();

        for (int i = 1; i < chars.length; i += 2) {
            chars[i] = shift(chars[i - 1], chars[i] - '0');
        }

        return new String(chars);
    }

    private char shift(char c, int x) {
        return (char) (c + x);
    }
}
