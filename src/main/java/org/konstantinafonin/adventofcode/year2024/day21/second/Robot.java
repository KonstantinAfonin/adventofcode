package org.konstantinafonin.adventofcode.year2024.day21.second;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class Robot {
    private final Keypad observableKeypad;
    private final Robot controllingRobot;

    public Robot(Keypad observableKeypad, Robot controllingRobot) {
        this.observableKeypad = observableKeypad;
        this.controllingRobot = controllingRobot;
    }

    public List<StatisticatedSequence> getShortestDirectionalSequences(StatisticatedSequence observingKeypadSequence) {

        List<String> pushFirstSequences = Keypad.getPushDirectionalSequences(observableKeypad, Keypad.A, observingKeypadSequence.firstSymbol);

        List<StatisticatedSequence> result = new ArrayList<>(toStatisticatedSequenceList(pushFirstSequences));

        for (Map.Entry<StatisticatedSequence.Link, Long> entry : observingKeypadSequence.links.entrySet()) {

            StatisticatedSequence.Link link = entry.getKey();
            Long numberOfLinks = entry.getValue();


            List<StatisticatedSequence> pushOptions = toStatisticatedSequenceList(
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
            List<StatisticatedSequence> controllingRobotResults = new ArrayList<>();
            for (StatisticatedSequence sequenceFromResult : result) {
                controllingRobotResults.addAll(controllingRobot.getShortestDirectionalSequences(sequenceFromResult));
            }

            result = controllingRobotResults;
        }

        result.sort(Comparator.comparingLong(StatisticatedSequence::length));

        long currentShortestResult = Long.MAX_VALUE;

        int truncateFrom = result.size();

        for (int i = 0; i < result.size(); i++) {
            long currentLength = result.get(i).length();
            if (currentLength > currentShortestResult) {
                truncateFrom = i;
            } else {
                currentShortestResult = currentLength;
            }
        }

        return result.subList(0, truncateFrom);
    }

    private List<StatisticatedSequence> toStatisticatedSequenceList(List<String> sequenceStrings) {
        return sequenceStrings.stream().map(StatisticatedSequence::new).toList();
    }
}