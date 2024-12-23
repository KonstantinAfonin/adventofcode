package adventofcode.year2024.day22.first;

import org.junit.Assert;
import org.junit.Test;
import org.konstantinafonin.adventofcode.year2024.day22.first.Secret;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SecretTest {

    @Test
    public void testNextSecret() {
        List<Long> expected = Arrays.asList(
                15887950L,
                16495136L,
                527345L,
                704524L,
                1553684L,
                12683156L,
                11100544L,
                12249484L,
                7753432L,
                5908254L
        );

        List<Long> actual = new ArrayList<>();

        long secret = 123;

        for (int i = 0; i < expected.size(); i++) {
            secret = Secret.nextSecret(secret);
            actual.add(secret);
        }

        Assert.assertEquals(expected, actual);
    }
}
