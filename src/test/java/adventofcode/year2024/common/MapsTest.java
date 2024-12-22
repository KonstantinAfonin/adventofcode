package adventofcode.year2024.common;

import common.Maps;
import org.junit.Assert;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

public class MapsTest {

    @Test
    public void testMaps() {
        Map<String, Long> map = new HashMap<>();

        Maps.increment(map, "A");
        Assert.assertEquals(
                Map.of("A", 1L),
                map
        );


        Maps.increment(map, "A");
        Assert.assertEquals(
                Map.of("A", 2L),
                map
        );

        Maps.decrement(map, "A");
        Assert.assertEquals(
                Map.of("A", 1L),
                map
        );

        Maps.decrement(map, "A");
        Assert.assertEquals(
                Map.of(),
                map
        );

    }

    @Test
    public void testAddAll() {
        Map<String, Long> addTo = new HashMap<>();
        addTo.put("A", 3L);
        addTo.put("B", 2L);

        Map<String, Long> addFrom = Map.of("B", 1L, "C", 3L);

        Maps.addAll(addTo, addFrom);

        Assert.assertEquals(
                Map.of("A", 3L, "B", 3L, "C", 3L),
                addTo
        );
    }

}
