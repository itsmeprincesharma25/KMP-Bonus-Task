package bonus;

import java.util.ArrayList;
import java.util.List;

/**
 * A simple and readable implementation of the Knuth–Morris–Pratt (KMP)
 * string searching algorithm.

 * I added human-friendly comments so the logic is easy to understand.
 */
public class KMPMatcher {

    /**
     * This method creates the LPS (Longest Prefix Suffix) array.
     * LPS tells us where to move inside the pattern when we have a mismatch.

     * Example:
     * pattern: "ababaca"
     * lps:     [0,0,1,2,3,0,1]
     */
    public static int[] computeLPS(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];

        int len = 0;     // length of previous longest prefix which is also suffix
        int i = 1;       // we start from index 1

        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    // fallback to previous longest prefix-suffix length
                    len = lps[len - 1];
                } else {
                    // nothing matches here
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

    /**
     * Searches all occurrences of 'pattern' inside 'text'
     * using the KMP algorithm.
     *
     * @return list of starting indices where pattern appears.
     */
    public static List<Integer> search(String text, String pattern) {
        List<Integer> output = new ArrayList<>();

        if (pattern.isEmpty()) return output; // avoid undefined behavior

        int n = text.length();
        int m = pattern.length();

        int[] lps = computeLPS(pattern);

        int i = 0; // pointer for text
        int j = 0; // pointer for pattern

        while (i < n) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;

                // full pattern matched
                if (j == m) {
                    output.add(i - j); // store starting index
                    j = lps[j - 1];    // continue searching for next matches
                }

            } else {
                if (j != 0) {
                    j = lps[j - 1];  // move pattern pointer using lps
                } else {
                    i++;            // move text pointer normally
                }
            }
        }

        return output;
    }
}
