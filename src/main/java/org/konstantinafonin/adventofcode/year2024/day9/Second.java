package org.konstantinafonin.adventofcode.year2024.day9;

import common.Resources;

import java.util.ArrayList;
import java.util.List;

public class Second {

    private static class FileSystem {

        private static final int EMPTY_SPACE = -1;
        private final List<Integer> blocks;

        public FileSystem(String serialized) {
            this.blocks = deserialize(serialized);
        }

        public void defragment() {

            int fileEndPosition = nextFileEnd(blocks.size() - 1, Integer.MAX_VALUE);
            int fileLength = fileLength(fileEndPosition);

            while (fileEndPosition > 0) {

                int currentFileId = blocks.get(fileEndPosition);

                int fileBeginningPosition = fileEndPosition - fileLength + 1;
                Integer beginningOfTheGap = beginningOfTheGap(fileEndPosition, fileLength);

                if (beginningOfTheGap != null) {
                    for (int i = 0; i < fileLength; i++) {
                        blocks.set(beginningOfTheGap + i, currentFileId);
                        blocks.set(fileBeginningPosition + i, EMPTY_SPACE);
                    }
                }

                fileEndPosition = nextFileEnd(fileBeginningPosition - 1, currentFileId);

                if (fileEndPosition >= 0) {
                    fileLength = fileLength(fileEndPosition);
                }
            }
        }

        private Integer beginningOfTheGap(int fileEndPosition, int fileLength) {
            int fileBeginningPosition = fileEndPosition - fileLength + 1;

            Integer beginningOfTheGap = null;
            int currentGapLength = 0;

            for (int i = 0; i < fileBeginningPosition; i++) {
                if (blocks.get(i) == EMPTY_SPACE) {
                    currentGapLength++;
                    if (beginningOfTheGap == null) {
                        beginningOfTheGap = i;
                    }

                    if (currentGapLength == fileLength) {
                        return beginningOfTheGap;
                    }
                } else {
                    currentGapLength = 0;
                    beginningOfTheGap = null;
                }
            }

            return null;
        }

        private int fileLength(int from) {

            int fileId = blocks.get(from);
            int shift = 1;
            while (from - shift >= 0 && blocks.get(from - shift) == fileId) {
                shift++;
            }

            return shift;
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

        private int nextFileEnd(int starting, int currentFileId) {
            for (int i = starting; i >= 0; i--) {
                int currentBlock = blocks.get(i);
                if (currentBlock != EMPTY_SPACE && currentBlock < currentFileId) {
                    return i;
                }
            }

            return -1;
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
        String line = new String(Resources.readBytes("adventofcode/year2024/day9/input_second.txt"));

        FileSystem fileSystem = new FileSystem(line);

        fileSystem.defragment();
        System.out.println(fileSystem.checkSum());
    }
}
