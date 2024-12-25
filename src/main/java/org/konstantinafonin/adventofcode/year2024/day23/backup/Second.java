package org.konstantinafonin.adventofcode.year2024.day23.backup;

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

    private static final Set<Set<String>> KNOWN_CLIQUES = new HashSet<>();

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

        Set<String> biggestCliqueSoFar = Collections.emptySet();

        int i = 0;

        for (Computer computer : computers.values()) {

            System.out.println("checking for computer " + computer + " " + ++i);

            Set<String> biggestClique = getBiggestClique(computer, biggestCliqueSoFar.size(), computers);
            if (biggestClique.size() > biggestCliqueSoFar.size()) {
                biggestCliqueSoFar = biggestClique;
                System.out.println("changing biggest clique to " + biggestClique);
            }
        }

        System.out.println("result = " + asNetworkString(biggestCliqueSoFar));
    }

    private static Set<String> getBiggestClique(Computer computer, long globallyBiggestClique, Map<String, Computer> computers) {

        Set<String> result = Collections.emptySet();

        for (String connectedComputerName : computer.connections) {

            System.out.println("connectedComputerName = " + connectedComputerName);

            Set<String> cliqueSoFar = new HashSet<>();
            cliqueSoFar.add(computer.name);
            cliqueSoFar.add(connectedComputerName);

            Set<String> uncheckedSubset = new HashSet<>(computer.connections);
            uncheckedSubset.remove(connectedComputerName);

            Set<String> biggestClique = getBiggestClique(cliqueSoFar, Math.max(result.size(), globallyBiggestClique), uncheckedSubset, computers);

            if (biggestClique.size() > result.size()) {
                result = biggestClique;
            }
        }

        return result;
    }

    private static Set<String> getBiggestClique(Set<String> cliqueSoFar, long biggestCliqueSoFar, Set<String> uncheckedSubset, Map<String, Computer> computers) {

        if (cliqueSoFar.size() + uncheckedSubset.size() <= biggestCliqueSoFar) {
            return cliqueSoFar;
        }

        Set<String> result = cliqueSoFar;

        //System.out.println("cliqueSoFar = " + cliqueSoFar);

        for (String uncheckedComputer : uncheckedSubset) {
            if (isClique(cliqueSoFar, uncheckedComputer, computers)) {
                Set<String> newCliqueSoFar = new HashSet<>(cliqueSoFar);
                Set<String> newUncheckedSubSet = new HashSet<>(uncheckedSubset);
                newUncheckedSubSet.remove(uncheckedComputer);
                newCliqueSoFar.add(uncheckedComputer);

                Set<String> biggestClique = getBiggestClique(newCliqueSoFar, biggestCliqueSoFar, newUncheckedSubSet, computers);
                if (biggestClique.size() > result.size()) {
                    result = biggestClique;
                    //System.out.println("biggestClique = " + biggestClique);
                }
            }
        }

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
