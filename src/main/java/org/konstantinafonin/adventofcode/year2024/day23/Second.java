package org.konstantinafonin.adventofcode.year2024.day23;

import common.Resources;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

public class Second {

    private static class Computer {
        private final String name;
        private final Set<String> connections;

        public Computer(String name, String connectedComputer) {
            this.name = name;
            this.connections = new HashSet<>();
            connections.add(connectedComputer);
        }

        public List<String> network() {
            List<String> result = new ArrayList<>();
            result.add(name);
            result.addAll(connections);
            return result;
        }

        public boolean isConnectedTo(String computer) {
            return connections.contains(computer);
        }

        public void addConnection(String computer) {
            connections.add(computer);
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
        String[] lines = Resources.readLines("adventofcode/year2024/day23/input_second.txt");

        Map<String, Computer> computers = new HashMap<>();

        for (String line : lines) {
            String[] splitted = Arrays.stream(line.split("-")).map(String::trim).toArray(String[]::new);

            String left = splitted[0];
            String right = splitted[1];

            addOrUpdate(computers, left, right);
            addOrUpdate(computers, right, left);
        }

        System.out.println(computers);
        System.out.println("computers.size() = " + computers.size());

        Set<Set<String>> currentGeneration = new HashSet<>();

        // making initial generation
        for (Computer computer : computers.values()) {
            String computerName = computer.name;

            for (String connection : computer.connections) {
                currentGeneration.add(new HashSet<>(Arrays.asList(computerName, connection)));
            }
        }

        System.out.println("currentGeneration.size() = " + currentGeneration.size());

        Set<Set<String>> nextGeneration;

        do {

            nextGeneration = new HashSet<>();

            for (Computer computer : computers.values()) {
                for (Set<String> clique: currentGeneration) {
                    if (!clique.contains(computer.name) && isClique(clique, computer.name, computers)) {
                        nextGeneration.add(newClique(clique, computer.name));
                    }
                }
            }

            if (nextGeneration.size() != 0) {
                currentGeneration = nextGeneration;
            }

            System.out.println("nextGeneration.size() = " + nextGeneration.size());
        } while (nextGeneration.size() != 0);

        System.out.println("asNetworkString(currentGeneration.iterator().next() = " + asNetworkString(currentGeneration.iterator().next()));

//        for (Set<String> clique : nextGeneration) {
//            if (clique.size() != 3) {
//                System.out.println("clique.size() = " + clique.size());
//            }
//        }


//        Set<String> biggestCliqueSoFar = Collections.emptySet();
//
//        int i = 0;
//
//        for (Computer computer : computers.values()) {
//
//            System.out.println("checking for computer " + computer + " " + ++i);
//
//            Set<String> biggestClique = getBiggestClique(computer, biggestCliqueSoFar.size(), computers);
//            if (biggestClique.size() > biggestCliqueSoFar.size()) {
//                biggestCliqueSoFar = biggestClique;
//                System.out.println("changing biggest clique to " + biggestClique);
//            }
//        }

        //System.out.println("result = " + asNetworkString(biggestCliqueSoFar));
    }

    private static Set<String> newClique(Set<String> existingClique, String newComputerName) {
        HashSet<String> result = new HashSet<>(existingClique);
        result.add(newComputerName);
        return result;
    }

    private static boolean isClique(Set<String> cliqueSoFar, String computerName, Map<String, Computer> computers) {
        Computer computer = computers.get(computerName);
        return computer.connections.containsAll(cliqueSoFar);
    }

    private static String asNetworkString(Collection<String> network) {
        Set<String> computers = new TreeSet<>(network);
        return String.join(",", computers);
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
