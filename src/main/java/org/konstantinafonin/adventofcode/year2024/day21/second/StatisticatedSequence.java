package org.konstantinafonin.adventofcode.year2024.day21.second;

import common.Maps;

import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class StatisticatedSequence implements Comparable<StatisticatedSequence> {

    public record Link(char left, char right) {}

    public final Map<Link, Long> links;
    public final char firstSymbol;
    public final char lastSymbol;

//    public String debugView;

    public StatisticatedSequence(String sequence) {
        this(stringToLinks(sequence), sequence.charAt(0), sequence.charAt(sequence.length() - 1));
    }

    public StatisticatedSequence(Map<Link, Long> links, char firstSymbol, char lastSymbol) {
        this.links = Collections.unmodifiableMap(links);
        this.firstSymbol = firstSymbol;
        this.lastSymbol = lastSymbol;
//        this.debugView = debugView;
    }

    public static StatisticatedSequence concatenate(StatisticatedSequence head, StatisticatedSequence tail) {
        Map<Link, Long> modifiableLinks = new HashMap<>(head.links);
        Maps.addAll(modifiableLinks, tail.links);

        Link connectingLink = new Link(head.lastSymbol, tail.firstSymbol);
        Maps.increment(modifiableLinks, connectingLink);

        return new StatisticatedSequence(modifiableLinks, head.firstSymbol, tail.lastSymbol);
    }

    public static void main(String[] args) {
        StatisticatedSequence first = new StatisticatedSequence("v<<A>^>A<A>A");
        StatisticatedSequence second = new StatisticatedSequence("<Av>A<^A>A");
        System.out.println(StatisticatedSequence.concatenate(first, second));
    }

    public static StatisticatedSequence multiply(StatisticatedSequence statisticatedSequence, long multiplier) {

        if (multiplier == 1) {
            return statisticatedSequence;
        }

        Map<Link, Long> modifiableLinks = new HashMap<>();

        for (Map.Entry<Link, Long> entry : statisticatedSequence.links.entrySet()) {
            modifiableLinks.put(entry.getKey(), entry.getValue() * multiplier);
        }

        Link connectingLink = new Link(statisticatedSequence.lastSymbol, statisticatedSequence.firstSymbol);
        modifiableLinks.put(connectingLink, multiplier - 1);

//        String resultDebugView = statisticatedSequence.debugView;

//        for (int i = 0; i < multiplier - 1; i++) {
//            resultDebugView = resultDebugView + statisticatedSequence.debugView;
//        }

        StatisticatedSequence result = new StatisticatedSequence(modifiableLinks, statisticatedSequence.firstSymbol, statisticatedSequence.lastSymbol);
        return result;
    }

    @Override
    public int compareTo(StatisticatedSequence o) {
        return Long.compare(length(), o.length());
    }

    public long length() {

        // compensating for number of links is one less than number of elements
        long result = 1;

        for (Map.Entry<Link, Long> entry : links.entrySet()) {
            result += entry.getValue();
        }
        return result;
    }

    private static Map<Link, Long> stringToLinks(String sequence) {

        if (sequence.length() < 1) {
            throw new RuntimeException("can't statisticate sequence " + sequence);
        }

        if (sequence.length() == 1) {
            return Collections.emptyMap();
        }

        Map<Link, Long> pairs = new HashMap<>();

        Character currentLeft = null;

        for (char pushAt : sequence.toCharArray()) {
            if (currentLeft != null) {
                Link link = new Link(currentLeft, pushAt);
                Maps.increment(pairs, link);
            }

            currentLeft = pushAt;
        }

        return pairs;
    }

    @Override
    public String toString() {
        return "StatisticatedSequence{" +
               "links=" + links +
               ", firstSymbol=" + firstSymbol +
               ", lastSymbol=" + lastSymbol +
               '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof StatisticatedSequence that)) return false;
        return firstSymbol == that.firstSymbol && lastSymbol == that.lastSymbol && Objects.equals(links, that.links);
    }

    @Override
    public int hashCode() {
        return Objects.hash(links, firstSymbol, lastSymbol);
    }
}
