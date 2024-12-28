package org.konstantinafonin.adventofcode.year2024.day24.second;

import common.Resources;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// TODO -- write test for this one
public class Second {

    public static final long MAX_SWITCHES = 4;

    public static void main(String[] args) {

        String line = new String(Resources.readBytes("adventofcode/year2024/day24/input_second.txt"));
        String[] splittedLine = line.split("\n\n");

        Machine machine = new Machine(splittedLine[1].split("\n"), MAX_SWITCHES);

        List<Machine> adderMachines = tryTransformToAdder(machine);
        for (Machine adderMachine : adderMachines) {
            System.out.println("adderMachine.switchesToString() = " + adderMachine.switchesToString());
        }
    }

    public record Setup(Machine machine, String carryoverWire) {
    }

    public static List<Machine> tryTransformToAdder(Machine initialMachine) {

        Setup initialSetup = new Setup(initialMachine, initialMachine.gates.get("x00 AND y00").output);

        List<Setup> currentSurface = Collections.singletonList(initialSetup);

        for (int i = 1; i <= initialMachine.outputBusSize - 1; i++) {

            List<Setup> newSurface = new ArrayList<>();

            for (Setup setup : currentSurface) {
                List<Setup> possibleSetups = makeAllPossibleSetupsForLayer(i, setup);
                for (Setup possibleSetup : possibleSetups) {
                    if (possibleSetup.machine.switches.size() <= 4) {
                        newSurface.add(possibleSetup);
                    }
                }
            }

            currentSurface = newSurface;
            System.out.println("new surface size on level " + i + " is " + newSurface.size());
        }

        List<Machine> result = new ArrayList<>();

        for (Setup setup : currentSurface) {
            if (setup.machine.switches.size() == setup.machine.maxSwitches && setup.carryoverWire.equals(Machine.busWire("z", initialMachine.outputBusSize))) {
                result.add(setup.machine);
            }
        }

        return result;
    }

    private static List<Setup> makeAllPossibleSetupsForLayer(int level, Setup currentSetup) {

        List<Setup> result = new ArrayList<>();

        Machine currentMachine = currentSetup.machine;

        for (String nMinusOneCarryoverCandidate : currentMachine.xorNonBusInputs()) {

            String w1Candidate = currentMachine.getSecondInput("XOR", nMinusOneCarryoverCandidate);

            for (String w2Candidate : currentMachine.orInputs()) {

                String w3Candidate = currentMachine.getSecondInput("OR", w2Candidate);

                List<String> nCarryoverCandidates;
                if (level == currentMachine.outputBusSize - 1) {
                    nCarryoverCandidates = Collections.singletonList(Machine.busWire("z", currentMachine.outputBusSize));
                } else {
                    nCarryoverCandidates = currentMachine.xorNonBusInputs();
                }

                for (String nCarryoverCandidate : nCarryoverCandidates) {
                    Machine machine = tryRewireMachine(
                            currentSetup,
                            level,
                            nMinusOneCarryoverCandidate,
                            w1Candidate,
                            w2Candidate,
                            w3Candidate,
                            nCarryoverCandidate);
                    if (machine != null) {
                        result.add(new Setup(machine, nCarryoverCandidate));
                    }
                }
            }
        }

        return result;
    }

    // xn XOR yn -> w1
    // w1 XOR COn-1 -> Zn
    // xn AND yn -> w2
    //
    // w1 AND COn-1 -> w3
    // w2 OR w3 -> COn
    private static Machine tryRewireMachine(Setup currentSetup,
                                            long level,
                                            String nMinusOneCarryover,
                                            String w1,
                                            String w2,
                                            String w3,
                                            String nCarryover) {
        Machine machine = currentSetup.machine.switchWires(currentSetup.carryoverWire, nMinusOneCarryover);
        if (machine != null) {
            machine = machine.switchWires(machine.findGate(w1, "XOR", nMinusOneCarryover).output, Machine.busWire("z", level));
        }
        if (machine != null) {
            machine = machine.switchWires(machine.findGate(Machine.busWire("x", level), "XOR", Machine.busWire("y", level)).output, w1);
        }
        if (machine != null) {
            machine = machine.switchWires(machine.findGate(Machine.busWire("x", level), "AND", Machine.busWire("y", level)).output, w2);
        }
        if (machine != null) {
            machine = machine.switchWires(machine.findGate(w1, "AND", nMinusOneCarryover).output, w3);
        }
        if (machine != null) {
            machine = machine.switchWires(machine.findGate(w2, "OR", w3).output, nCarryover);
        }

        return machine;
    }
}