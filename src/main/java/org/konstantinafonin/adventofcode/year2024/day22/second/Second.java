package org.konstantinafonin.adventofcode.year2024.day22.second;

import common.Maps;
import common.Resources;
import org.konstantinafonin.adventofcode.year2024.day22.Secret;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Second {

    public static final int NUMBER_OF_SECRETS = 2000;

    public static void main(String[] args) {
        String[] lines = Resources.readLines("adventofcode/year2024/day22/input_second.txt");

        Map<String, Long> globalSellPatternsToPrice = new HashMap<>();

        for (String line : lines) {
            long secret = Long.parseLong(line);

            List<PriceCondition> priceDynamics = priceDynamics(secret);
            Set<Map.Entry<String, Long>> sellPatternsToPrice = sellPatternsToPrice(priceDynamics).entrySet();
            for (Map.Entry<String, Long> sellPatternToPrice : sellPatternsToPrice) {
                Maps.add(globalSellPatternsToPrice, sellPatternToPrice.getKey(), sellPatternToPrice.getValue());
            }
        }

        long result = getMaxValue(globalSellPatternsToPrice);
        System.out.println("result = " + result);
    }

    private record PriceCondition(long currentSecret, long currentPrice, long deltaFromPrevious) {
    }

    private static List<PriceCondition> priceDynamics(long secret) {
        List<PriceCondition> result = new ArrayList<>();

        long previousPrice = Secret.price(secret);
        long price;
        for (int i = 0; i < NUMBER_OF_SECRETS; i++) {
            secret = Secret.nextSecret(secret);
            price = Secret.price(secret);
            result.add(new PriceCondition(secret, price, price - previousPrice));
            previousPrice = price;
        }

        return result;
    }

    private static Map<String, Long> sellPatternsToPrice(List<PriceCondition> priceDynamics) {

        Map<String, Long> result = new HashMap<>();

        for (int i = 3; i < priceDynamics.size(); i++) {
            PriceCondition lastPriceCondition = priceDynamics.get(i);
            String key = String.format("%s:%s:%s:%s",
                    priceDynamics.get(i - 3).deltaFromPrevious,
                    priceDynamics.get(i - 2).deltaFromPrevious,
                    priceDynamics.get(i - 1).deltaFromPrevious,
                    lastPriceCondition.deltaFromPrevious);
            Long value = lastPriceCondition.currentPrice;

            if (!result.containsKey(key)) {
//                if (result.get(key) < value) {
//                    result.remove(key);
//                    result.put(key, value);
//                }
                result.put(key, value);
            }
//            } else {
//
//            }
        }

        return result;
    }

    private static long getMaxValue(Map<String, Long> sellPatternToPrice) {
        long result = -1;
        String key = null;
        for (Map.Entry<String, Long> entry : sellPatternToPrice.entrySet()) {
            Long value = entry.getValue();
            if (value > result) {
                result = value;
                key = entry.getKey();
            }
        }
        System.out.println("key is " + key);
        return result;
    }

}
