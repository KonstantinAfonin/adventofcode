package org.konstantinafonin.adventofcode.year2024.day17;

import common.Resources;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.lang.Long.parseLong;

public class First {

    @FunctionalInterface
    public interface Instruction {
        void execute(Machine machine, long operand);
    }


    private static class Machine {
        private int instructionPointer;
        private long registerA;
        private long registerB;
        private long registerC;

        private final List<String> output;

        private static final Map<Long, Instruction> instructions;

        static {

            instructions = new HashMap<>();

            instructions.put(0L, Machine::adv);
            instructions.put(1L, Machine::bxl);
            instructions.put(2L, Machine::bst);
            instructions.put(3L, Machine::jnz);
            instructions.put(4L, Machine::bxc);
            instructions.put(5L, Machine::out);
            instructions.put(6L, Machine::bdv);
            instructions.put(7L, Machine::cdv);
        }

        public Machine(long registerA, long registerB, long registerC) {
            this.registerA = registerA;
            this.registerB = registerB;
            this.registerC = registerC;

            output = new ArrayList<>();
            instructionPointer = 0;
        }

        public void run(List<String> programStrings) {
            List<Long> program = programStrings.stream().map(Long::parseLong).toList();

            while(instructionPointer < program.size()) {
                Long currentInstructionCode = program.get(instructionPointer);
                Long currentInstructionOperand = program.get(instructionPointer + 1);
                Instruction instruction = instructions.get(currentInstructionCode);
                instruction.execute(this, currentInstructionOperand);
            }
        }

        private static long literal(long value) {
            return value;
        }

        private static long combo(Machine machine, long operand) {
            if (operand >= 0 && operand <= 3) {
                return literal(operand);
            } else if (operand == 4) {
                return machine.registerA;
            } else if (operand == 5) {
                return machine.registerB;
            } else if (operand == 6) {
                return machine.registerC;
            } else {
                throw new RuntimeException("invalid operand provided for combo operator: " + operand);
            }
        }

        private static void adv(Machine machine, long operand) {
            machine.registerA = dv(machine, operand);
            machine.moveInstructionPointerToNext();
        }

        private static long dv(Machine machine, long operand) {
            double numerator = machine.registerA;
            double denominator = Math.pow(2, combo(machine, operand));

            return Math.round(Math.floor(numerator / denominator));
        }

        private static void bxl(Machine machine, long operand) {
            machine.registerB = machine.registerB ^ literal(operand);
            machine.moveInstructionPointerToNext();
        }

        private static void bst(Machine machine, long operand) {
            machine.registerB = combo(machine, operand) % 8;
            machine.moveInstructionPointerToNext();
        }

        private static void jnz(Machine machine, long operand) {
            if (machine.registerA == 0) {
                machine.moveInstructionPointerToNext();
            } else {
                machine.instructionPointer = (int)literal(operand);
                // instruction pointer shouldn't move
            }
        }

        private static void bxc(Machine machine, long operand) {
            // operand is ignored for legacy reasons
            machine.registerB = machine.registerB ^ machine.registerC;

            machine.moveInstructionPointerToNext();
        }

        private static void out(Machine machine, long operand) {
            long value = combo(machine, operand) % 8;
            machine.output.add(Long.toString(value));
            System.out.printf("A: %s, B: %s, C: %s, out: %s\n", machine.registerA, machine.registerB, machine.registerC, value);
            machine.moveInstructionPointerToNext();
        }

        private static void bdv(Machine machine, long operand) {
            machine.registerB = dv(machine, operand);

            machine.moveInstructionPointerToNext();
        }

        private static void cdv(Machine machine, long operand) {
            machine.registerC = dv(machine, operand);

            machine.moveInstructionPointerToNext();
        }

        private void moveInstructionPointerToNext() {
            instructionPointer += 2;
        }

        public String displayOutput() {
            return String.join(",", output);
        }
    }

    public static void main(String[] args) {
        String line = new String(Resources.readBytes("adventofcode/year2024/day17/input_first.txt"));

        System.out.println(line);

        Pattern pattern = Pattern.compile("Register A: (\\d+)\nRegister B: (\\d+)\nRegister C: (\\d+)\n\nProgram: (.+)");
        Matcher matcher = pattern.matcher(line);

        if (!matcher.find()) {
            System.out.println("invalid input " + line);
        }

        String registerAString = matcher.group(1);
        String registerBString = matcher.group(2);
        String registerCString = matcher.group(3);
        String programString = matcher.group(4);

        System.out.println("registerAString = " + registerAString);
        System.out.println("registerBString = " + registerBString);
        System.out.println("registerCString = " + registerCString);
        System.out.println("programString = " + programString);

        List<String> program = Arrays.asList(programString.split(","));

        Machine machine = new Machine(parseLong(registerAString), parseLong(registerBString), parseLong(registerCString));

        machine.run(program);
        System.out.println("machine.displayOutput() = " + machine.displayOutput());
    }


}
