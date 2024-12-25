package org.konstantinafonin.adventofcode.year2024.day24;

import common.Resources;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class First {

    private static class Wire {
        private Long value;
        private final String name;

        public Wire(String name, Long value) {
            this.value = value;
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

    private static class Gate {
        private final Wire leftInput;
        private final Wire rightInput;
        private final Wire output;

        private final BiFunction<Long, Long, Long> function;

        public Gate(Wire leftInput, Wire rightInput, Wire output, BiFunction<Long, Long, Long> function) {
            this.leftInput = leftInput;
            this.rightInput = rightInput;
            this.output = output;
            this.function = function;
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

    private static final Map<String, BiFunction<Long, Long, Long>> FUNCTIONS = Map.of(
            "AND", (left, right) -> (left == 1 && right == 1) ? 1L : 0L,
            "OR", (left, right) -> (left == 1 || right == 1) ? 1L : 0L,
            "XOR", (left, right) -> (!Objects.equals(left, right)) ? 1L : 0L
    );

    private static final List<Gate> gates = new ArrayList<>();
    private static final Map<String, Wire> wires = new HashMap<>();

    private static Gate gate(String leftWireName, String rightWireName, String outputWireName, String operationString) {
        Wire leftWire = findOrCreateEmpty(leftWireName);
        Wire rightWire = findOrCreateEmpty(rightWireName);
        Wire outputWire = findOrCreateEmpty(outputWireName);

        return new Gate(leftWire, rightWire, outputWire, FUNCTIONS.get(operationString));
    }

    private static Wire findOrCreateEmpty(String wireName) {
        if (wires.containsKey(wireName)) {
            return wires.get(wireName);
        } else {
            Wire newWire = new Wire(wireName, null);
            wires.put(wireName, newWire);
            return newWire;
        }
    }

    private static final Pattern Z_WIRE_PATTERN = Pattern.compile("z(\\d+)");

    private static long combineZWires() {
        Map<Integer, Wire> zWires = new HashMap<>();
        for (Wire wire : wires.values()) {
            Matcher matcher = Z_WIRE_PATTERN.matcher(wire.name);
            if (matcher.matches()) {
                int wireNumber = Integer.parseInt(matcher.group(1), 10);
                zWires.put(wireNumber, wire);
            }
        }

        StringBuilder binaryValueString = new StringBuilder();

        for (int i = zWires.size() - 1; i >= 0; i--) {
            System.out.println(zWires.get(i));
            binaryValueString.append(zWires.get(i).value);
        }

        System.out.println("binaryValueString = " + binaryValueString);
        return Long.parseLong(binaryValueString.toString(), 2);
    }

    public static void main(String[] args) {
        String line = new String(Resources.readBytes("adventofcode/year2024/day24/input_first.txt"));

        String[] splittedLine = line.split("\n\n");
        String[] wiresStrings = splittedLine[0].split("\n");
        String[] gatesStrings = splittedLine[1].split("\n");

        for (String wireString : wiresStrings) {
            List<String> splittedWireString = Arrays.stream(wireString.split(": ")).map(String::trim).toList();
            String wireName = splittedWireString.get(0);
            long wireValue = Long.parseLong(splittedWireString.get(1));
            wires.put(wireName, new Wire(wireName, wireValue));
        }

        Pattern gateStringPattern = Pattern.compile("(.+) (AND|OR|XOR) (.+) -> (.+)");

        for (String gateString : gatesStrings) {
            Matcher matcher = gateStringPattern.matcher(gateString);
            if (!matcher.find()) {
                throw new RuntimeException("can't match " + gateString);
            }

            String leftWireName = matcher.group(1).trim();
            String rightWireName = matcher.group(3).trim();
            String operationString = matcher.group(2).trim();
            String outputWireName = matcher.group(4).trim();

            gates.add(gate(leftWireName, rightWireName, outputWireName, operationString));
        }

        System.out.println("wires = " + wires);
        System.out.println("gates = " + gates);

        boolean needDischargeMore;

        do {
            needDischargeMore = false;

            for (Gate gate : gates) {
                if (!gate.discharged()) {
                    gate.tryDischarge();
                    needDischargeMore = true;
                }
            }
        } while (needDischargeMore);

        System.out.println("wires = " + wires);

        long result = combineZWires();

        System.out.println("result = " + result);
    }
}
