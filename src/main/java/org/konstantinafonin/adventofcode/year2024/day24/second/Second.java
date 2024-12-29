package org.konstantinafonin.adventofcode.year2024.day24.second;

import common.Resources;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

        long startTime = System.currentTimeMillis();

        Gate x00XorY00 = initialMachine.gates.get("x00 XOR y00");
        x00XorY00.canUse = false;
        x00XorY00.canSwitch = false;
        Gate x00AndY00 = initialMachine.gates.get("x00 AND y00");
        x00AndY00.canUse = false;
        x00XorY00.canSwitch = false;
        Setup initialSetup = new Setup(initialMachine, x00AndY00.output);

        Set<Setup> currentSurface = Collections.singleton(initialSetup);

        for (int i = 1; i <= initialMachine.outputBusSize - 1; i++) {

            Set<Setup> newSurface = new HashSet<>();

            for (Setup setup : currentSurface) {
                Set<Setup> possibleSetups = makeAllPossibleSetupsForLayer(i, setup);
                for (Setup possibleSetup : possibleSetups) {
                    if (possibleSetup.machine.switches.size() <= 4) {
                        newSurface.add(possibleSetup);
                    }
                }
            }

            currentSurface = newSurface;
            System.out.println("new surface size on level " + i + " is " + newSurface.size());
            long endTime = System.currentTimeMillis();
            System.out.println("time to complete: " + (endTime - startTime) / 1000);
            startTime = endTime;
        }

        List<Machine> result = new ArrayList<>();

        for (Setup setup : currentSurface) {
            if (setup.machine.switches.size() == setup.machine.maxSwitches && setup.carryoverWire.equals(Machine.busWire("z", initialMachine.outputBusSize))) {
                result.add(setup.machine);
            }
        }

        return result;
    }

    private static Set<Setup> makeAllPossibleSetupsForLayer(int level, Setup currentSetup) {



        Set<Setup> result = new HashSet<>();

        Machine currentMachine = currentSetup.machine;

        for (String nMinusOneCarryoverCandidate : currentMachine.xorNonBusInputs()) {

            String w1Candidate = currentMachine.getSecondInput("XOR", nMinusOneCarryoverCandidate);

            for (String w2Candidate : currentMachine.orInputs()) {

                String w3Candidate = currentMachine.getSecondInput("OR", w2Candidate);

                String nCarryoverLink = currentMachine.findGate(w3Candidate, "OR", w2Candidate).output;

                if (level == currentMachine.outputBusSize - 1) {
                    nCarryoverLink = Machine.busWire("z", currentMachine.outputBusSize);
                }

                //for (String nCarryoverCandidate : nCarryoverCandidates) {
                Machine machine = tryRewireMachine(
                        currentSetup,
                        level,
                        nMinusOneCarryoverCandidate,
                        w1Candidate,
                        w2Candidate,
                        w3Candidate,
                        nCarryoverLink);
                if (machine != null) {
                    result.add(new Setup(machine, nCarryoverLink));
                }
                //}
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

        //System.out.printf("level = %s : trying COn-1 = %s, w1 = %s, w2 = %s, w3 = %s, COn = %s\nswitchesSize = %s\n", level, nMinusOneCarryover, w1, w2, w3, nCarryover, currentSetup.machine.switches.size());

        Machine machineCopy = new Machine(currentSetup.machine);

        boolean canRewire = machineCopy.trySwitch(currentSetup.carryoverWire, nMinusOneCarryover);

        String failedMoment = "";

        if (canRewire) {
            Gate gate = machineCopy.findGate(w1, "XOR", nMinusOneCarryover);
            String w1XorCarryoverOutput = gate.output;
            String zLevel = Machine.busWire("z", level);
//            System.out.println("at 1");
            canRewire = machineCopy.trySwitch(w1XorCarryoverOutput, zLevel);
            gate.canUse = false;
        }
        if (canRewire) {
            Gate gate = machineCopy.findGate(Machine.busWire("x", level), "XOR", Machine.busWire("y", level));
            String xLevelXorYLevel = gate.output;
            //          System.out.println("at 2");
            canRewire = machineCopy.trySwitch(xLevelXorYLevel, w1);
            gate.canUse = false;
        } else {
            failedMoment = "1";
        }
        if (canRewire) {
            Gate gate = machineCopy.findGate(Machine.busWire("x", level), "AND", Machine.busWire("y", level));
            String xLevelAndYLevel = gate.output;
            //        System.out.println("at 3");
            canRewire = machineCopy.trySwitch(xLevelAndYLevel, w2);
            gate.canUse = false;
        } else {
            failedMoment = "2";
        }
        if (canRewire) {
            Gate gate = machineCopy.findGate(w1, "AND", nMinusOneCarryover);
            String w1AndCarryover = gate.output;
            //      System.out.println("switching " + w1AndCarryover + " to " + w3);
            canRewire = machineCopy.trySwitch(w1AndCarryover, w3);
            gate.canUse = false;
        } else {
            failedMoment = "3";
        }

        if (canRewire) {
            Gate gate = machineCopy.findGate(w2, "OR", w3);
            String w2OrW3 = gate.output;
            //    System.out.println("switching " + w2OrW3 + " to " + nCarryover);
            canRewire = machineCopy.trySwitch(w2OrW3, nCarryover);
            gate.canUse = false;
        } else {
            failedMoment = "4";
        }

        //System.out.println("machine = " + machine + " failed monent = " + failedMoment);

        if (canRewire) {
            return machineCopy;
        } else {
            return null;
        }

    }
}