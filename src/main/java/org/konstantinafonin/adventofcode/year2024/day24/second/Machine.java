package org.konstantinafonin.adventofcode.year2024.day24.second;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Machine {

    /* *********** FIELDS ************ */
    private final List<Gate> gates = new ArrayList<>();
    private final Map<String, Wire> wires = new HashMap<>();

    private final List<Wire> xWires;
    private final List<Wire> yWires;
    private final List<Wire> zWires;

    /* ******** CONSTRUCTORS ********* */
    public Machine(String[] gatesStrings) {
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

        xWires = getWiresByPrefix("x");
        yWires = getWiresByPrefix("y");
        zWires = getWiresByPrefix("z");
    }

    /* ************* API ************* */
    public void purgeWires() {
        for (Wire wire : wires.values()) {
            wire.value = null;
        }
    }

    public void setInputWires(String[] wiresStrings) {
        for (String wireString : wiresStrings) {
            List<String> splittedWireString = Arrays.stream(wireString.split(": ")).map(String::trim).toList();
            String wireName = splittedWireString.get(0);
            long wireValue = Long.parseLong(splittedWireString.get(1));
            wires.get(wireName).value = wireValue;
        }
    }

    public void calculate() {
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
    }

    public long getZ() {
        StringBuilder binaryValueString = new StringBuilder();

        for (int i = zWires.size() - 1; i >= 0; i--) {
            binaryValueString.append(zWires.get(i).value);
        }

        return Long.parseLong(binaryValueString.toString(), 2);

    }

//    public String tryTransformToAdder(String x, String y, String expectedZ) {
    // TODO -- implement switch method
    // TODO -- implement get switch options

    /* ********** INTERNAL *********** */
    private Gate gate(String leftWireName, String rightWireName, String outputWireName, String operationString) {
        Wire leftWire = findOrCreate(leftWireName);
        Wire rightWire = findOrCreate(rightWireName);
        Wire outputWire = findOrCreate(outputWireName);

        return new Gate(leftWire, rightWire, outputWire, operationString);
    }

    private Wire findOrCreate(String wireName) {
        if (wires.containsKey(wireName)) {
            return wires.get(wireName);
        } else {
            Wire newWire = new Wire(wireName);
            wires.put(wireName, newWire);
            return newWire;
        }
    }

    private static final String WIRE_PATTERN_TEMPLATE = "%s(\\d+)";

    private List<Wire> getWiresByPrefix(String prefix) {
        Pattern pattern = Pattern.compile(String.format(WIRE_PATTERN_TEMPLATE, prefix));

        TreeMap<Integer, Wire> wiresMap = new TreeMap<>();
        for (Wire wire : wires.values()) {
            Matcher matcher = pattern.matcher(wire.name);
            if (matcher.matches()) {
                int wireNumber = Integer.parseInt(matcher.group(1), 10);
                wiresMap.put(wireNumber, wire);
            }
        }

        return new ArrayList<>(wiresMap.values());
    }
}
