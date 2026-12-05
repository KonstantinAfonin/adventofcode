package adventofcode.year2024.day24.second;

import common.Resources;
import org.junit.Assert;
import org.junit.Test;
import org.konstantinafonin.adventofcode.year2024.day24.second.Machine;
import org.konstantinafonin.adventofcode.year2024.day24.second.Second;

import java.util.List;

public class SecondTest {

    @Test
    public void testSecond() {

        String[] lines = Resources.readLines("adventofcode/year2024/day24/second/test_gates_failed.txt");

        Machine machine = new Machine(lines, 1);

//        List<Machine> adderMachines = Second.tryTransformToAdder(machine);
//
//        Assert.assertEquals(1, adderMachines.size());
//        Assert.assertEquals("w32,z03", adderMachines.get(0).switchesToString());
    }
}
