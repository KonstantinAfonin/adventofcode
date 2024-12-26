package adventofcode.year2024.day24.second;

import common.Resources;
import org.junit.Assert;
import org.junit.Test;
import org.konstantinafonin.adventofcode.year2024.day24.second.Machine;

public class MachineTest {
    @Test
    public void testCalculate() {
        Machine machine = new Machine(Resources.readLines("adventofcode/year2024/day24/second/test_gates.txt"));

        long expectedZ = 48806532300520L;

        machine.setInputWires(Resources.readLines("adventofcode/year2024/day24/second/test_inputs.txt"));
        machine.calculate();
        Assert.assertEquals(expectedZ, machine.getZ());

        machine.purgeWires();

        machine.setInputWires(Resources.readLines("adventofcode/year2024/day24/second/test_inputs.txt"));
        machine.calculate();
        Assert.assertEquals(expectedZ, machine.getZ());
    }
}
