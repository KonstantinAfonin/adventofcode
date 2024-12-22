package org.konstantinafonin.adventofcode.year2024.day21.second;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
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

    private Map<StatisticatedSequence, Set<StatisticatedSequence>> cache = new HashMap<>();

    public Set<StatisticatedSequence> getShortestDirectionalSequences(StatisticatedSequence observingKeypadSequence) throws Exception {

        if (cache.containsKey(observingKeypadSequence)) {
            return cache.get(observingKeypadSequence);
        }

        Set<String> pushFirstSequences = Keypad.getPushDirectionalSequences(observableKeypad, Keypad.A, observingKeypadSequence.firstSymbol);

        Set<StatisticatedSequence> result = new HashSet<>(toStatisticatedSequenceSet(pushFirstSequences));

        for (Map.Entry<StatisticatedSequence.Link, Long> entry : observingKeypadSequence.links.entrySet()) {

            StatisticatedSequence.Link link = entry.getKey();
            Long numberOfLinks = entry.getValue();


            Set<StatisticatedSequence> pushOptions = toStatisticatedSequenceSet(
                    Keypad.getPushDirectionalSequences(observableKeypad, link.left(), link.right())
            );

            List<StatisticatedSequence> newResult = new ArrayList<>();
                for (StatisticatedSequence sequenceFromResult : result) {
                    for (StatisticatedSequence pushOption : pushOptions) {
                        // order doesn't matter as all directional sequences end with A
                        newResult.add(StatisticatedSequence.concatenate(sequenceFromResult, StatisticatedSequence.multiply(pushOption, numberOfLinks)));
                    }
                }

                result.clear();
                result.addAll(newResult);
        }

        if (controllingRobot != null) {

            //System.out.println("trying robot " + robotNumber + " with " + result.size() + " options");

            Set<StatisticatedSequence> controllingRobotResults = new HashSet<>();
            for (StatisticatedSequence sequenceFromResult : result) {

                //System.out.println("going down to robot number " + controllingRobot.robotNumber);
                controllingRobotResults.addAll(controllingRobot.getShortestDirectionalSequences(sequenceFromResult));
            }

            result = controllingRobotResults;
        }

        Set<StatisticatedSequence> shortestSequences = getShortestSequences(result);

        cache.put(observingKeypadSequence, shortestSequences);

        return shortestSequences;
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

        return result;
    }

    private Set<StatisticatedSequence> toStatisticatedSequenceSet(Set<String> sequenceStrings) {
        return sequenceStrings.stream().map(StatisticatedSequence::new).collect(Collectors.toSet());
    }
}