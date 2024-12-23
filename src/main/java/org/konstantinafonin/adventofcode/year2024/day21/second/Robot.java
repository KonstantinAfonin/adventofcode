package org.konstantinafonin.adventofcode.year2024.day21.second;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class Robot {
    private final Keypad observableKeypad;
    private final Robot controllingRobot;
    private final int robotNumber;

    public Robot(Keypad observableKeypad, Robot controllingRobot, int robotNumber) {
        this.observableKeypad = observableKeypad;
        this.controllingRobot = controllingRobot;
        this.robotNumber = robotNumber;
    }

    private Map<StatisticatedSequence, StatisticatedSequence> cache = new HashMap<>();

    public StatisticatedSequence getShortestDirectionalSequence(StatisticatedSequence observingKeypadSequence) throws Exception {

        if (cache.containsKey(observingKeypadSequence)) {
            return cache.get(observingKeypadSequence);
        }

        Set<String> pushFirstSequences = Keypad.getPushDirectionalSequences(observableKeypad, Keypad.A, observingKeypadSequence.firstSymbol);
        //System.out.println("pushFirstSequences = " + pushFirstSequences + " in robot " + robotNumber + " (go from A to " + observingKeypadSequence.firstSymbol + " and push)");

        //System.out.println("searching for globally shortest sequences for " + pushFirstSequences + " in robot " + robotNumber);
        StatisticatedSequence result = getGloballyShortestSequence(new HashSet<>(toStatisticatedSequenceSet(pushFirstSequences)));

        //System.out.println("result (contains only push first sequence from A to " + observingKeypadSequence.firstSymbol + ") = " + result + " in robot " + robotNumber);

        for (Map.Entry<StatisticatedSequence.Link, Long> entry : observingKeypadSequence.links.entrySet()) {

            StatisticatedSequence.Link link = entry.getKey();
            Long numberOfLinks = entry.getValue();


            Set<StatisticatedSequence> pushOptions = toStatisticatedSequenceSet(
                    Keypad.getPushDirectionalSequences(observableKeypad, link.left(), link.right())
            );

            //System.out.println("pushOptions = " + pushOptions + " for " + link + " in robot " + robotNumber);

            StatisticatedSequence globallyShortestSequence = getGloballyShortestSequence(pushOptions);

            //System.out.println("globallyShortestSequence = " + globallyShortestSequence + " for entry " + entry.getKey() + ", multiplier " + entry.getValue() + " in robot " + robotNumber);

            StatisticatedSequence multiply = StatisticatedSequence.multiply(globallyShortestSequence, numberOfLinks);
//            System.out.println("multiply = " + multiply);
//            System.out.println("result before concatenation = " + result);
            result = StatisticatedSequence.concatenate(result, multiply);

//            System.out.println("result = " + result + " after " + link + " in robot " + robotNumber);
        }

        cache.put(observingKeypadSequence, result);

//        System.out.println("FINAL result = " + result + " for observing keypad sequence " + observingKeypadSequence + " in robot " + robotNumber);

        return result;
    }

    private StatisticatedSequence getGloballyShortestSequence(Set<StatisticatedSequence> statisticatedSequences) throws Exception {

        Set<StatisticatedSequence> result = new HashSet<>();

        for (StatisticatedSequence statisticatedSequence : statisticatedSequences) {
            if (controllingRobot != null) {
                //System.out.println("asking robot " + controllingRobot.robotNumber + " about " + statisticatedSequence);
                result.add(controllingRobot.getShortestDirectionalSequence(statisticatedSequence));
            } else {
                result.add(statisticatedSequence);
            }
        }

//        System.out.println("result in getGloballyShortestSequences = " + result + " for " + statisticatedSequences + " in robot " + robotNumber);

        return getShortestSequences(result).iterator().next();
    }

    private Set<StatisticatedSequence> getShortestSequences(Set<StatisticatedSequence> statisticatedSequences) {

        TreeSet<StatisticatedSequence> treeSet = new TreeSet<>(statisticatedSequences);

        long currentMinimumLength = Long.MAX_VALUE;

        Iterator<StatisticatedSequence> iterator = treeSet.iterator();

        Set<StatisticatedSequence> result = new HashSet<>();

        StatisticatedSequence currentSequence = iterator.next();

        while (currentSequence.length() < currentMinimumLength) {
            result.add(currentSequence);
            currentMinimumLength = currentSequence.length();
            if (iterator.hasNext()) {
                currentSequence = iterator.next();
            } else {
                break;
            }

        }

        //System.out.println("shortestSequences = " + result + " for " + statisticatedSequences);

        return result;
    }

    private Set<StatisticatedSequence> toStatisticatedSequenceSet(Set<String> sequenceStrings) {
        return sequenceStrings.stream().map(StatisticatedSequence::new).collect(Collectors.toSet());
    }
}