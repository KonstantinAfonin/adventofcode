package org.konstantinafonin.adventofcode.year2024.day24.second;

import common.Resources;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

// TODO -- write test for this one
public class Second {

    public static final long MAX_SWITCHES = 4;

    public static void main(String[] args) {

        String line = new String(Resources.readBytes("adventofcode/year2024/day24/input_second.txt"));
        String[] splittedLine = line.split("\n\n");

        Machine machine = new Machine(splittedLine[1].split("\n"), MAX_SWITCHES);

        detectCorruptedGates(machine.gates);

    }

    private static void detectCorruptedGates(Map<String, Gate> gates) {

        Pattern xorBusInput = Pattern.compile("[x|y|z]\\d\\d XOR [x|y|z]\\d\\d");

        Pattern zBusWire = Pattern.compile("z\\d\\d");

        Set<Gate> brokenGates = new HashSet<>();

        System.out.print("XOR of 2 non-bus should be zNN: w1 XOR COn-1 -> Zn\n\n");
        // XOR of 2 non-bus should be zNN: w1 XOR COn-1 -> Zn
        for (Map.Entry<String, Gate> gateEntry : gates.entrySet()) {
            Gate gate = gateEntry.getValue();
            String key = gateEntry.getKey();
            if (gate.operation.equals("XOR") && !xorBusInput.matcher(gateEntry.getKey()).matches()) {
                String output = gate.output;
                if (!zBusWire.matcher(output).matches()) {
                    brokenGates.add(gate);
                    System.out.println(gateEntry.getKey());
                    System.out.println(gate);
                }
            }
        }

        System.out.print("\nwhenever Zn is output, gate should be non-bus XOR: w1 XOR COn-1 -> Zn\n\n");
        // whenever Zn is output, gate should be non-bus XOR: w1 XOR COn-1 -> Zn
        Pattern internalXor = Pattern.compile("\\D\\D\\D XOR \\D\\D\\D");

        for (Map.Entry<String, Gate> gateEntry : gates.entrySet()) {
            Gate gate = gateEntry.getValue();
            if (zBusWire.matcher(gate.output).matches() &&
                !internalXor.matcher(gateEntry.getKey()).matches() &&
                !gate.output.equals("z00") &&
                !gate.output.equals("z45")
            ) {
                brokenGates.add(gate);
                System.out.println(gateEntry.getKey());
                System.out.println(gate);
            }
        }

        System.out.print("\noutput of bus XOR should be input to non-bus XOR\n\n");
        for (Map.Entry<String, Gate> gateEntry : gates.entrySet()) {

            Gate gate = gateEntry.getValue();

            if (xorBusInput.matcher(gateEntry.getKey()).matches() && !gateEntry.getValue().output.equals("z00")) {
                String output = gateEntry.getValue().output;

                boolean properOutput = false;
                for (Gate anotherGate : gates.values()) {
                    if (anotherGate.operation.equals("XOR") && anotherGate.inputs.contains(output)) {
                        properOutput = true;
                    }
                }

                if (!properOutput) {
                    brokenGates.add(gateEntry.getValue());
                    System.out.println(gateEntry.getKey());
                    System.out.println(gate);
                }
            }
        }

        Pattern busAnd = Pattern.compile("[x|y|z]\\d\\d AND [x|y|z]\\d\\d");
        System.out.print("\noutput of bus AND should be input of OR\n\n");

        for (Map.Entry<String, Gate> gateEntry : gates.entrySet()) {
            Gate gate = gateEntry.getValue();

            if (busAnd.matcher(gateEntry.getKey()).matches() && !gateEntry.getKey().equals("x00 AND y00")) {

                boolean properOutput = false;

                for (Gate anotherGate : gates.values()) {

                    if (anotherGate.operation.equals("OR") && anotherGate.inputs.contains(gate.output)) {
                        properOutput = true;
                    }
                }

                if (!properOutput) {
                    brokenGates.add(gate);
                    System.out.println(gateEntry.getKey());
                    System.out.println(gate);
                }
            }
        }

        System.out.print("\nbrokenGates.size() = " + brokenGates.size() + "\n\n");
        for (Gate gate : brokenGates) {
            System.out.println(gate);
        }

        TreeSet<String> switchedOutputs = brokenGates.stream().map((gate) -> gate.output).collect(Collectors.toCollection(TreeSet::new));

        System.out.println(String.join(",", switchedOutputs));
    }

//    public String switchesToString() {
//        TreeSet<String> result = new TreeSet<>();
//
//        for (Machine.Switch _switch : switches) {
//            result.addAll(_switch.switchedWires.stream().toList());
//        }
//
//        return String.join(",", result);
//    }


    // xn XOR yn -> w1
    // w1 XOR COn-1 -> Zn
    // xn AND yn -> w2
    //
    // w1 AND COn-1 -> w3
    // w2 OR w3 -> COn
}