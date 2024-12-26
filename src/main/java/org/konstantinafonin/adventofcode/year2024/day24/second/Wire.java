package org.konstantinafonin.adventofcode.year2024.day24.second;

import java.util.Objects;

public class Wire {

    public Long value;
    public final String name;

    public Wire(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Wire{" +
               "value=" + value +
               ", name='" + name + '\'' +
               '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Wire wire)) return false;
        return Objects.equals(name, wire.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
