package common;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class UnorderedPair<T> {
    public final Set<T> elements;

    public UnorderedPair(T one, T two) {
        if (one.equals(two)) {
            throw new RuntimeException("elements shouldn't be equal");
        }

        HashSet<T> hashSet = new HashSet<>();
        hashSet.add(one);
        hashSet.add(two);

        elements = Collections.unmodifiableSet(hashSet);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UnorderedPair<?> that)) return false;
        return Objects.equals(elements, that.elements);
    }

    @Override
    public int hashCode() {
        return Objects.hash(elements);
    }

    @Override
    public String toString() {
        return elements.toString();
    }
}
