package common;

import java.util.Map;

public class Maps {

    /* ************* API ************* */
    public static <K> void increment(Map<K, Long> modifiableMap, K key) {
        add(modifiableMap, key ,1L);
    }

    public static <K> void decrement(Map<K, Long> modifiableMap, K key) {
        Long currentNumber = modifiableMap.get(key);
        if (currentNumber == null || currentNumber == 0) {
            throw new RuntimeException("can't decrement below 0");
        }

        long newNumber = currentNumber - 1;

        if (newNumber == 0) {
            modifiableMap.remove(key);
        } else {
            modifiableMap.put(key, modifiableMap.get(key) - 1);
        }
    }

    public static <K> void addAll(Map<K,Long> modifiableAddTo, Map<K, Long> addFrom) {
        for (Map.Entry<K, Long> entry : addFrom.entrySet()) {
            add(modifiableAddTo, entry.getKey(), entry.getValue());
        }
    }

    /* ********** INTERNAL *********** */
    private static <K> void add(Map<K, Long> modifiableMap, K key, Long value) {
        modifiableMap.putIfAbsent(key, 0L);
        modifiableMap.put(key, modifiableMap.get(key) + value);
    }
}
