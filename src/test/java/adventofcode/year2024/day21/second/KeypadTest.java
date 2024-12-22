package adventofcode.year2024.day21.second;

import org.junit.Assert;
import org.junit.Test;
import org.konstantinafonin.adventofcode.year2024.day21.second.Keypad;

import java.util.Arrays;
import java.util.List;

public class KeypadTest {

    @Test
    public void testPushDirectionalSequences() {
        Keypad numericKeypad = Keypad.numericKeypad();
        List<String> actual = Keypad.getPushDirectionalSequences(numericKeypad, '0', '9');
        Assert.assertEquals(Arrays.asList("^^^>A", "^^>^A", "^>^^A", ">^^^A"), actual);

        actual = Keypad.getPushDirectionalSequences(numericKeypad, '0', '7');
        Assert.assertEquals(Arrays.asList("^^^<A", "^^<^A", "^<^^A"), actual);

        actual = Keypad.getPushDirectionalSequences(numericKeypad, '0', '0');
        Assert.assertEquals(List.of("A"), actual);
    }

}
