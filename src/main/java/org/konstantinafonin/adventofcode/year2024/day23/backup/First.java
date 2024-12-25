package org.konstantinafonin.adventofcode.year2024.day23.backup;

import common.Resources;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class First {

    private static class Network {
        private Set<String> computers;
        public Network(String first, String second) {
            computers = new HashSet<>();
            computers.add(first);
            computers.add(second);
        }

        public void addComputer(String computer) {
            computers.add(computer);
        }

        public void merge(Network network) {
            computers.addAll(network.computers);
        }

        @Override
        public String toString() {
            return "Network{" +
                   "computers=" + computers +
                   '}';
        }
    }

    public static void main(String[] args) {
        String[] lines = Resources.readLines("adventofcode/year2024/day23/input_first.txt");
        Map<String, Network> computerToNetwork = new HashMap<>();

        for (String line : lines) {
            String[] computers = line.split("-");
            resolveNetwork(computers[0], computers[1], computerToNetwork);
        }

        long result = 0;

        for (Network network : computerToNetwork.values()) {
            if (fitsResult(network)) {
                System.out.println("network fits result = " + network);
                result++;
            }
        }

        System.out.println("result = " + result);
    }

    private static boolean fitsResult(Network network) {
        Set<String> computers = network.computers;
        if (computers.size() == 3) {
            for (String computer : computers) {
                if (computer.contains("t")) {
                    return true;
                }
            }
        }

        return false;
    }

    private static void resolveNetwork(String firstComputer, String secondComputer, Map<String, Network> computerToNetwork) {

        Network firstNetwork = computerToNetwork.get(firstComputer);
        Network secondNetwork = computerToNetwork.get(secondComputer);

        // cases:
        // - no networks so far
        // - one of computers is in the network
        // - both computers in different networks
        // - both computers in the same network

        Network result;

        if (firstNetwork == null && secondNetwork == null) {
            result = new Network(firstComputer, secondComputer);
            computerToNetwork.put(firstComputer, result);
            computerToNetwork.put(secondComputer, result);
        } else if (firstNetwork == null || secondNetwork == null) {
            result = firstNetwork == null ? secondNetwork : firstNetwork;
            result.addComputer(firstComputer);
            result.addComputer(secondComputer);
            computerToNetwork.put(firstComputer, result);
            computerToNetwork.put(secondComputer, result);
        } else if (firstNetwork != secondNetwork) {
            firstNetwork.merge(secondNetwork);

            result = firstNetwork;

            for (String computer : result.computers) {
                computerToNetwork.put(computer, result);
            }
        }


    }
}
