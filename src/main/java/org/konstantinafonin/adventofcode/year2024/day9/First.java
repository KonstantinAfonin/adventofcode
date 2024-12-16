package org.konstantinafonin.adventofcode.year2024.day9;

import common.Resources;

import java.util.ArrayList;
import java.util.List;

public class First {

    private static class FileSystem {

        private static final int EMPTY_SPACE = -1;
        private final List<Integer> blocks;

        public FileSystem(String serialized) {
            this.blocks = deserialize(serialized);
        }

        public void defragment() {

            int from = nextFrom(blocks.size() - 1);
            int to = nextTo(0);

            while (from > to) {
                blocks.set(to, blocks.get(from));
                blocks.set(from, EMPTY_SPACE);
                to = nextTo(to);
                from = nextFrom(from);
            }
        }

        public long checkSum() {

            long result = 0;

            for (int i = 0; i < blocks.size(); i++) {

                int block = blocks.get(i);

                if (block != EMPTY_SPACE) {
                    result += (long) block * i;
                }
            }

            return result;
        }

        private int nextTo(int starting) {
            int to = starting;
            while (to < blocks.size() && blocks.get(to) != -1) to++;
            return to;
        }

        private int nextFrom(int starting) {
            int from = starting;
            while (from >= 0 && blocks.get(from) == -1) from--;
            return from;
        }

        private List<Integer> deserialize(String line) {
            List<Integer> result = new ArrayList<>();

            int currentFileId = EMPTY_SPACE;
            for (int i = 0; i < line.length(); i++) {

                int currentTupleLength = Integer.parseInt(Character.toString(line.charAt(i)));

                int tupleElementValue = EMPTY_SPACE; // space

                if (i % 2 == 0) {
                    tupleElementValue = ++currentFileId;
                }

                for (int tupleI = 0; tupleI < currentTupleLength; tupleI++) {
                    result.add(tupleElementValue);
                }
            }
            return result;
        }

        @Override
        public String toString() {

            StringBuilder result = new StringBuilder();

            for (Integer block : blocks) {
                if (block == EMPTY_SPACE) {
                    result.append(".");
                } else {
                    result.append(block);
                }
            }

            return result.toString();
        }
    }

    public static void main(String[] args) {
        String line = new String(Resources.readBytes("adventofcode/year2024/day9/input_first.txt"));

        FileSystem fileSystem = new FileSystem(line);

        fileSystem.defragment();
        System.out.println(fileSystem.checkSum());

        System.out.println(fileSystem);
    }
}
