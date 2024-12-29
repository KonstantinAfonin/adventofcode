package org.konstantinafonin.adventofcode.year2024.day24.second;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Gate {

    public Set<String> inputs;
    public String output;
    public boolean canSwitch;
    public boolean canUse;

    public final String operation;

    public Gate(String leftInput, String rightInput, String output, String operationString) {

        Set<String> mutableInputs = new HashSet<>();
        mutableInputs.add(leftInput);
        mutableInputs.add(rightInput);
        this.inputs = Collections.unmodifiableSet(mutableInputs);

        this.output = output;
        this.operation = operationString;

        this.canSwitch = true;
        this.canUse = true;
    }

    public Gate(Set<String> inputs, String output, String operationString, boolean canSwitch, boolean canUse) {
        this.inputs = inputs;
        this.output = output;
        this.operation = operationString;
        this.canSwitch = canSwitch;
        this.canUse = canUse;
    }

    @Override
    public String toString() {
        return "Gate{" +
               "inputs=" + inputs +
               ", output='" + output + '\'' +
               ", operation='" + operation + '\'' +
               '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Gate gate)) return false;
        return Objects.equals(inputs, gate.inputs) && Objects.equals(output, gate.output) && Objects.equals(operation, gate.operation);
    }

    @Override
    public int hashCode() {
        return Objects.hash(inputs, output, operation);
    }
}