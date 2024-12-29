package org.konstantinafonin.adventofcode.year2024.day24.second;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// TODO -- cover machine with tests
public class Machine {

    private static class Switch {
        private final Set<String> switchedWires;

        public Switch(String first, String second) {
            this.switchedWires = new HashSet<>();
            switchedWires.add(first);
            switchedWires.add(second);
        }
    }

    /* *********** FIELDS ************ */
    public final Map<String, Gate> gates;
    public final List<Switch> switches;
    public final long maxSwitches;
    public final long outputBusSize;

    /* ******** CONSTRUCTORS ********* */
    // TODO -- test it
    public Machine(String[] gatesStrings, long maxSwitches) {

        this.maxSwitches = maxSwitches;

        gates = new HashMap<>();
        switches = new ArrayList<>();

        Pattern gateStringPattern = Pattern.compile("(.+) (AND|OR|XOR) (.+) -> (.+)");

        long currentOutputBusSize = 0;

        for (String gateString : gatesStrings) {
            Matcher matcher = gateStringPattern.matcher(gateString);
            if (!matcher.find()) {
                throw new RuntimeException("can't match " + gateString);
            }

            String leftWireName = matcher.group(1).trim();
            String rightWireName = matcher.group(3).trim();
            String operationString = matcher.group(2).trim();
            String outputWireName = matcher.group(4).trim();

            String gateName = leftWireName + " " + operationString + " " + rightWireName;

            gates.put(gateName, new Gate(leftWireName, rightWireName, outputWireName, operationString));

            if (outputWireName.startsWith("z")) {
                long currentNumber = Long.parseLong(outputWireName.substring(1), 10);
                if (currentNumber > currentOutputBusSize) {
                    currentOutputBusSize = currentNumber;
                }
            }
        }

        outputBusSize = currentOutputBusSize;
    }

    // copying constructor
    // TODO -- test it
    private Machine(Machine machineToCopy) {
        this.maxSwitches = machineToCopy.maxSwitches;
        this.outputBusSize = machineToCopy.outputBusSize;

        Map<String, Gate> gatesToCopy = machineToCopy.gates;

        this.switches = new ArrayList<>(machineToCopy.switches);
        this.gates = new HashMap<>();

        for (Map.Entry<String, Gate> gateEntry : gatesToCopy.entrySet()) {

            Gate gateToCopy = gateEntry.getValue();
            gates.put(
                    gateEntry.getKey(),
                    new Gate(gateToCopy.inputs, gateToCopy.output, gateToCopy.operation, gateToCopy.canSwitch));
        }
    }

    /* ************* API ************* */
    public static String busWire(String busName, long level) {
        String levelString = Long.toString(level);
        return busName + (levelString.length() == 1 ? "0" + levelString : levelString);
    }

    // TODO -- test it, take canTrySwitch into consideration
    public List<String> orInputs() {
        List<String> result = new ArrayList<>();

        for (Map.Entry<String, Gate> entry : gates.entrySet()) {
            if (entry.getKey().contains(" OR ") && entry.getValue().canSwitch) {
                result.addAll(entry.getValue().inputs);
            }
        }

        return result;
    }

    // TODO -- test it, take canTrySwitch into consideration
    public List<String> xorNonBusInputs() {
        List<String> result = new ArrayList<>();

        Pattern xorBusInput = Pattern.compile("[x|y|z]\\d\\d XOR [x|y|z]\\d\\d");
        for (Map.Entry<String, Gate> entry : gates.entrySet()) {
            if (entry.getValue().operation.equals("XOR") && !xorBusInput.matcher(entry.getKey()).matches() && entry.getValue().canSwitch) {
                result.addAll(entry.getValue().inputs);
            }
        }

        return result;
    }

    // TODO -- test it
    public String switchesToString() {
        TreeSet<String> result = new TreeSet<>();

        for (Switch _switch : switches) {
            result.addAll(_switch.switchedWires.stream().toList());
        }

        return String.join(",", result);
    }

    // TODO -- test it, test that the output is expected, also test that existing one didn't change
    public Machine switchWires(String firstWire, String secondWire) {

        Machine result = new Machine(this);

        if (firstWire.equals(secondWire)) {
            Gate gate = result.findGateByOutput(firstWire);
            gate.canSwitch = false;
        } else {
            //System.out.println("switching " + firstWire + " with " + secondWire);
            if (result.switches.size() >= result.maxSwitches) {
                return null;
            } else {
                result.switches.add(new Switch(firstWire, secondWire));
            }

            Gate firstGate = result.findGateByOutput(firstWire);
            Gate secondGate = result.findGateByOutput(secondWire);

            if (!firstGate.canSwitch || !secondGate.canSwitch) {
                return null;
            }

            String temp = firstGate.output;

            firstGate.output = secondGate.output;
            firstGate.canSwitch = false;

            secondGate.output = temp;
            secondGate.canSwitch = false;
        }

        return result;
    }

    // TODO -- test it
    public Gate findGate(String firstInput, String operation, String secondInput) {
        for (Gate gate : gates.values()) {
            if (gate.operation.equals(operation) && gate.inputs.contains(firstInput) && gate.inputs.contains(secondInput)) {
                return gate;
            }
        }
        throw new RuntimeException("can't find gate " + firstInput + " " + operation + " " + secondInput);
    }

    // TODO -- test it
    public String getSecondInput(String operation, String firstInput) {
        for (Gate gate : gates.values()) {
            if (gate.operation.equals(operation) && gate.inputs.contains(firstInput)) {

                Iterator<String> iterator = gate.inputs.iterator();
                String firstFromIterator = iterator.next();
                if (firstFromIterator.equals(firstInput)) {
                    return iterator.next();
                } else {
                    return firstFromIterator;
                }
            }
        }

        throw new RuntimeException("can't find second input for " + operation + " " + firstInput);
    }

    /* ********** INHERITED ********** */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Machine machine)) return false;
        return maxSwitches == machine.maxSwitches && outputBusSize == machine.outputBusSize && Objects.equals(gates, machine.gates) && Objects.equals(switches, machine.switches);
    }

    @Override
    public int hashCode() {
        return Objects.hash(gates, switches, maxSwitches, outputBusSize);
    }

    /* ********** INTERNAL *********** */
    private Gate findGateByOutput(String wire) {
        for (Gate gate : gates.values()) {
            if (gate.output.equals(wire)) {
                return gate;
            }
        }
        throw new RuntimeException("can't find gate by output " + wire);
    }
}
