package adventofcode.year2024.day21.second;

import org.junit.Assert;
import org.junit.Test;
import org.konstantinafonin.adventofcode.year2024.day21.second.Keypad;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class KeypadTest {

    @Test
    public void testPushDirectionalSequences() {
        Keypad numericKeypad = Keypad.numericKeypad();
        Set<String> actual = Keypad.getPushDirectionalSequences(numericKeypad, '0', '9');
        Assert.assertEquals(new HashSet<>(Arrays.asList("^^^>A", "^^>^A", "^>^^A", ">^^^A")), actual);

        actual = Keypad.getPushDirectionalSequences(numericKeypad, '0', '7');
        Assert.assertEquals(new HashSet<>(Arrays.asList("^^^<A", "^^<^A", "^<^^A")), actual);

        actual = Keypad.getPushDirectionalSequences(numericKeypad, '0', '0');
        Assert.assertEquals(new HashSet<>(List.of("A")), actual);

        Keypad directionalKeypad = Keypad.directionalKeypad();
        actual = Keypad.getPushDirectionalSequences(directionalKeypad, 'A', '<');
        Assert.assertEquals(new HashSet<>(List.of("v<<A", "<v<A")), actual);

        Assert.assertEquals(4, Keypad.DIRECTIONAL_SEQUENCES_CACHE.size());

        Assert.assertEquals(3, Keypad.DIRECTIONAL_SEQUENCES_CACHE.get("NUMERIC-0-7").size());
        actual = Keypad.getPushDirectionalSequences(numericKeypad, '0', '7');
        Assert.assertEquals(new HashSet<>(Arrays.asList("^^^<A", "^^<^A", "^<^^A")), actual);
    }

}
