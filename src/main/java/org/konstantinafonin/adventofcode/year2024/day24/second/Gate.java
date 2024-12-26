package org.konstantinafonin.adventofcode.year2024.day24.second;

import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;

public class Gate {

    private static final Map<String, BiFunction<Long, Long, Long>> FUNCTIONS = Map.of(
            "AND", (left, right) -> (left == 1 && right == 1) ? 1L : 0L,
            "OR", (left, right) -> (left == 1 || right == 1) ? 1L : 0L,
            "XOR", (left, right) -> (!Objects.equals(left, right)) ? 1L : 0L
    );

    private final Wire leftInput;
    private final Wire rightInput;
    private final Wire output;

    private final BiFunction<Long, Long, Long> function;

    public Gate(Wire leftInput, Wire rightInput, Wire output, String operationString) {
        this.leftInput = leftInput;
        this.rightInput = rightInput;
        this.output = output;
        this.function = FUNCTIONS.get(operationString);
    }

    public boolean discharged() {
        return output.value != null;
    }

    public void tryDischarge() {
        if (leftInput.value != null && rightInput.value != null) {
            output.value = function.apply(leftInput.value, rightInput.value);
        }
    }

    @Override
    public String toString() {
        return "Gate{" +
               "leftInput=" + leftInput +
               ", rightInput=" + rightInput +
               ", output=" + output +
               ", function=" + function +
               '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Gate gate)) return false;
        return Objects.equals(leftInput, gate.leftInput) && Objects.equals(rightInput, gate.rightInput) && Objects.equals(output, gate.output) && Objects.equals(function, gate.function);
    }

    @Override
    public int hashCode() {
        return Objects.hash(leftInput, rightInput, output, function);
    }
}