package org.konstantinafonin.adventofcode.year2024.day17.backup;

import common.Resources;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.lang.Long.parseLong;

public class Second {

//    @FunctionalInterface
//    public interface ReverseInstruction {
//        List<MachineState> reverseExecute(MachineState machineState, long operand);
//    }
//
//    private static final Map<Long, ReverseInstruction> reverseInstructions;
//
//    static {
//        reverseInstructions = new HashMap<>();
//        reverseInstructions.put(1L, MachineState::reverseBxl);
//        reverseInstructions.put(2L, MachineState::reverseBst);
//    }
//
//    @FunctionalInterface
//    public interface VerifyingFunction {
//        boolean verify(MachineState machineState, long targetValue);
//    }
//
//    private static class MachineState {
//        private final long registerA;
//        private final long registerB;
//        private final long registerC;
//
//        public MachineState(long registerA, long registerB, long registerC) {
//            this.registerA = registerA;
//            this.registerB = registerB;
//            this.registerC = registerC;
//        }
//
//        private static long literal(long value) {
//            return value;
//        }
//
//        private static long combo(MachineState machine, long operand) {
//            if (operand >= 0 && operand <= 3) {
//                return literal(operand);
//            } else if (operand == 4) {
//                return machine.registerA;
//            } else if (operand == 5) {
//                return machine.registerB;
//            } else if (operand == 6) {
//                return machine.registerC;
//            } else {
//                throw new RuntimeException("invalid operand provided for combo operator: " + operand);
//            }
//        }
//
//        private static List<MachineState> reverseBxl(MachineState machineState, long operand) {
//            return Collections.singletonList(new MachineState(
//                    machineState.registerA,
//                    machineState.registerB ^ literal(operand),
//                    machineState.registerC)
//            );
//        }
//
//        private static List<MachineState> reverseBst(MachineState machineState, long operand) {
//            long operandCombo = combo(machineState, operand);
//            machine.registerB = combo(machine, operand) % 8;
//            machine.moveInstructionPointerToNext();
//
//        }
//    }
//
//    private static class OutputVerifier {
//
//        private final List<Long> reversedOutputs;
//        private final VerifyingFunction verifyingFunction;
//
//        private int position;
//
//        public OutputVerifier(String targetOutput, VerifyingFunction verifyingFunction) {
//
//            this.verifyingFunction = verifyingFunction;
//
//            String[] strings = targetOutput.split(",");
//            reversedOutputs = new ArrayList<>();
//            for (int i = strings.length - 1; i >= 0; i--) {
//                reversedOutputs.add(Long.parseLong(strings[i]));
//            }
//
//            position = 0;
//        }
//
//        public List<MachineState> verifyAgainstCurrentOutput(List<MachineState> machineStates) {
//
//            List<MachineState> result = new ArrayList<>();
//
//            long targetOutput = reversedOutputs.get(position);
//
//            for (MachineState machineState : machineStates) {
//                if (verifyingFunction.verify(machineState, targetOutput)) {
//                    result.add(machineState);
//                }
//            }
//
//            return result;
//        }
//
//        public boolean hasNext() {
//            return position >= reversedOutputs.size() - 1;
//        }
//
//        public void next() {
//            position++;
//        }
//
//    }
//
//    public static void main(String[] args) {
//
//        // here might be variabilities, so might need to have generator: A=0, B = 8x, C = [0, 1, 3]
//        MachineState initialState = new MachineState(0, 0, 0);
//
//        OutputVerifier outputVerifier = new OutputVerifier("2,4,1,1,7,5,1,5,0,3,4,3,5,5,3,0", (machineState, targetValue) -> machineState.registerB % 8 == targetValue);
//
//
//        // OUTPUT verifier: verifies that B % 8 == current output
//        // SEQUENCE: reverse sequence
//        // each reverse operation produces a set of states
//        // each reverse operation is applied on the
//
//        String line = new String(Resources.readBytes("adventofcode/year2024/day17/input_second.txt"));
//
//        System.out.println(line);
//
//        Pattern pattern = Pattern.compile("Register A: (\\d+)\nRegister B: (\\d+)\nRegister C: (\\d+)\n\nProgram: (.+)");
//        Matcher matcher = pattern.matcher(line);
//
//        if (!matcher.find()) {
//            System.out.println("invalid input " + line);
//        }
//
//        String registerAString = matcher.group(1);
//        String registerBString = matcher.group(2);
//        String registerCString = matcher.group(3);
//        String programString = matcher.group(4);
//
//        System.out.println("registerAString = " + registerAString);
//        System.out.println("registerBString = " + registerBString);
//        System.out.println("registerCString = " + registerCString);
//        System.out.println("programString = " + programString);
//
//        List<String> program = Arrays.asList(programString.split(","));
//
//        Machine machine = new Machine(parseLong(registerAString), parseLong(registerBString), parseLong(registerCString));
//
//        machine.run(program);
//        System.out.println("machine.displayOutput() = " + machine.displayOutput());
//    }
//
//
}
