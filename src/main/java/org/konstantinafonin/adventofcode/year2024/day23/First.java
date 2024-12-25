package org.konstantinafonin.adventofcode.year2024.day23;

import common.Resources;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeSet;

public class First {

    private static class Computer {
        private final String name;
        private final List<String> connections;

        public Computer(String name, String connectedComputer) {
            this.name = name;
            this.connections = new ArrayList<>();
            connections.add(connectedComputer);
        }

        public boolean isConnectedTo(String computer) {
            return connections.contains(computer);
        }

        public void addConnection(String computer) {
            if (!connections.contains(computer)) {
                connections.add(computer);
            }
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Computer computer)) return false;
            return Objects.equals(name, computer.name) && Objects.equals(connections, computer.connections);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, connections);
        }

        @Override
        public String toString() {
            return "Computer{" +
                   "name='" + name + '\'' +
                   ", connections=" + new TreeSet<>(connections) +
                   '}';
        }
    }

    public static void main(String[] args) {
        String[] lines = Resources.readLines("adventofcode/year2024/day23/input_first.txt");

        Map<String, Computer> computers = new HashMap<>();

        for (String line : lines) {
            String[] splitted = Arrays.stream(line.split("-")).map(String::trim).toArray(String[]::new);

            String left = splitted[0];
            String right = splitted[1];

            addOrUpdate(computers, left, right);
            addOrUpdate(computers, right, left);
        }

        System.out.println(computers);

        TreeSet<String> triples = new TreeSet<>();

        for (Computer computer : computers.values()) {

            for (int i = 0; i < computer.connections.size(); i++) {
                String first = computer.connections.get(i);
                for (int j = i + 1; j < computer.connections.size(); j++) {
                    String second = computer.connections.get(j);

                    if (computers.get(first).isConnectedTo(second)) {
                        String triple = tripleString(computer.name, first, second);
                        if (triple.startsWith("t") || triple.contains(",t")) {
                            triples.add(triple);
                        }
                    }
                }
            }
        }

        System.out.println(String.join("\n", triples));

        long result = triples.size();
        System.out.println("result = " + result);
    }

    private static String tripleString(String first, String second, String third) {
        return String.join(",", new TreeSet<>(Arrays.asList(first, second, third)));
    }

    private static void addOrUpdate(Map<String, Computer> computers, String computerName, String connection) {
        if (computers.containsKey(computerName)) {
            Computer existingComputer = computers.get(computerName);
            existingComputer.addConnection(connection);
        } else {
            computers.put(computerName, new Computer(computerName, connection));
        }
    }
}
