package bonus;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * JUnit 5 test suite for KMPMatcher.

 * To run these tests with Maven, add the following dependency to your pom.xml:

 * <dependency>
 *   <groupId>org.junit.jupiter</groupId>
 *   <artifactId>junit-jupiter</artifactId>
 *   <version>5.9.3</version>
 *   <scope>test</scope>
 * </dependency>

 * Then run: mvn test
 */
public class KMPMatcherTest {

    @Test
    @DisplayName("Short example finds overlapping matches")
    void shortTest() {
        String text = "ababcababa";
        String pattern = "aba";
        List<Integer> expected = Arrays.asList(0, 5, 7);
        List<Integer> actual = KMPMatcher.search(text, pattern);
        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Medium example finds single match")
    void mediumTest() {
        String text = "THIS IS A TEST TEXT";
        String pattern = "TEST";
        List<Integer> expected = Collections.singletonList(10);
        List<Integer> actual = KMPMatcher.search(text, pattern);
        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Long repetitive input")
    void longTest() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 1000; i++) sb.append('a');
        sb.append('b');
        for (int i = 0; i < 1000; i++) sb.append('a');
        String text = sb.toString();

        StringBuilder pb = new StringBuilder();
        for (int i = 0; i < 500; i++) pb.append('a');
        pb.append('b');
        String pattern = pb.toString();

        List<Integer> expected = Collections.singletonList(500);
        List<Integer> actual = KMPMatcher.search(text, pattern);
        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Pattern not present returns empty list")
    void noMatchTest() {
        String text = "abcdefg";
        String pattern = "hij";
        List<Integer> actual = KMPMatcher.search(text, pattern);
        assertTrue(actual.isEmpty());
    }

    @Test
    @DisplayName("Pattern longer than text")
    void patternLongerThanText() {
        String text = "short";
        String pattern = "thispatternislong";
        List<Integer> actual = KMPMatcher.search(text, pattern);
        assertTrue(actual.isEmpty());
    }

    @Test
    @DisplayName("Empty pattern returns empty list (expected behavior)")
    void emptyPattern() {
        String text = "any text";
        String pattern = "";
        List<Integer> actual = KMPMatcher.search(text, pattern);
        assertTrue(actual.isEmpty());
    }
}
