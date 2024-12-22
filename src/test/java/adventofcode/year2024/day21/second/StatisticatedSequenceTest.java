package adventofcode.year2024.day21.second;

import org.junit.Assert;
import org.junit.Test;
import org.konstantinafonin.adventofcode.year2024.day21.second.StatisticatedSequence;

import java.util.Map;

public class StatisticatedSequenceTest {

    @Test
    public void testStatsticatedSequence() {

        assertStatisticatedSequence(
                "A>>>>AA",
                Map.of(
                        new StatisticatedSequence.Link('A', 'A'), 1L,
                        new StatisticatedSequence.Link('>', '>'), 3L,
                        new StatisticatedSequence.Link('>', 'A'), 1L,
                        new StatisticatedSequence.Link('A', '>'), 1L
                )
        );
    }

    @Test(expected = RuntimeException.class)
    public void testStatisticateEmpty() {
        assertStatisticatedSequence(
                "",
                Map.of()
        );
    }

    @Test(expected = RuntimeException.class)
    public void testTooShort() {
        assertStatisticatedSequence(
                "A",
                Map.of(
                        new StatisticatedSequence.Link('A', 'A'), 1L
                )
        );
    }

    @Test
    public void testConcatenate() {

        StatisticatedSequence head = new StatisticatedSequence(">^");
        StatisticatedSequence tail = new StatisticatedSequence(">^");

        StatisticatedSequence expected = new StatisticatedSequence(">^>^");
        StatisticatedSequence actual = StatisticatedSequence.concatenate(head, tail);

        Assert.assertEquals(expected, actual);

        expected = new StatisticatedSequence(">^>^^");
        actual = StatisticatedSequence.concatenate(actual, '^');

        Assert.assertEquals(expected, actual);
    }

    private void assertStatisticatedSequence(String sequenceString, Map<StatisticatedSequence.Link, Long> expectedMap) {
        StatisticatedSequence statisticatedSequence = new StatisticatedSequence(sequenceString);
        Assert.assertEquals(sequenceString.length(), statisticatedSequence.length());
        Assert.assertEquals(expectedMap, statisticatedSequence.links);
    }
}
