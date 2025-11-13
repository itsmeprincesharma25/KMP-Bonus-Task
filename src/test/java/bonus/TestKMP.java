package bonus;

import java.util.List;

/**
 * Simple test class that demonstrates the KMP algorithm
 * with short, medium, and long test cases.
 */
public class TestKMP {

    public static void main(String[] args) {

        // ---------------- Short Test ----------------
        String text1 = "ababcababa";
        String pattern1 = "aba";
        List<Integer> r1 = KMPMatcher.search(text1, pattern1);

        System.out.println("Short Test:");
        System.out.println("Text: " + text1);
        System.out.println("Pattern: " + pattern1);
        System.out.println("Matches: " + r1); // Expected: [0, 5, 7]
        System.out.println();


        // ---------------- Medium Test ----------------
        String text2 = "THIS IS A TEST TEXT";
        String pattern2 = "TEST";
        List<Integer> r2 = KMPMatcher.search(text2, pattern2);

        System.out.println("Medium Test:");
        System.out.println("Text: " + text2);
        System.out.println("Pattern: " + pattern2);
        System.out.println("Matches: " + r2); // Expected: [10]
        System.out.println();


        // ---------------- Long Test ----------------
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 1000; i++) sb.append("a");
        sb.append("b");
        for (int i = 0; i < 1000; i++) sb.append("a");
        String longText = sb.toString();

        StringBuilder pb = new StringBuilder();
        for (int i = 0; i < 500; i++) pb.append("a");
        pb.append("b");
        String longPattern = pb.toString();

        List<Integer> r3 = KMPMatcher.search(longText, longPattern);

        System.out.println("Long Test:");
        System.out.println("Text length: " + longText.length());
        System.out.println("Pattern length: " + longPattern.length());
        System.out.println("Matches: " + r3); // Expected: [500]
    }
}
