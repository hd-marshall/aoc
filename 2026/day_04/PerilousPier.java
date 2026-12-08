package day_04;

import utils.utils;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PerilousPier {

    // PART ONE.
    public static Integer partOne(List<String> stringList) {
        Integer totalCost = 0;

        // loop every barcode.
        for (int i = 0; i < stringList.size(); i++) {

            String currWord = stringList.get(i);
            String uniqueLetters = "";

            // get all the different colours in the barcode.
            for (int letter = 0; letter < currWord.length(); letter++) {

                // '?' is an unknown colour, not a colour that needs its own instruction.
                if (currWord.charAt(letter) != '?'
                        && !uniqueLetters.contains(String.valueOf(currWord.charAt(letter)))) {

                    uniqueLetters += String.valueOf(currWord.charAt(letter));
                }
            }

            // every different colour needs its own instruction, so the sequence can't be shorter than this.
            Integer minPossibleSequence = Math.max(1, uniqueLetters.length());

            // the whole barcode always works as its own sequence.
            Integer shortestSequence = currWord.length();

            // try each sequence length from smallest to biggest, the first one that works is the shortest.
            for (int sequenceLength = minPossibleSequence; sequenceLength <= currWord.length(); sequenceLength++) {

                if (isValidSequenceLength(currWord, sequenceLength)) {

                    shortestSequence = sequenceLength;
                    break;
                }
            }

            // the printer charges one per instruction.
            totalCost += shortestSequence;
        }

        return totalCost;
    }

    // PART TWO.
    public static Integer partTwo(List<String> stringList) {

        // every barcode stuck together as one big barcode.
        String joinedWord = String.join("", stringList);

        // partOne takes a list so the big barcode goes in a list of its own.
        List<String> joinedList = new ArrayList<>();
        joinedList.add(joinedWord);

        return partOne(joinedList);
    }

    // checks if a sequence of this length can be repeated to make the original word, '?' can be any colour.
    private static boolean isValidSequenceLength(String originalWord, Integer sequenceLength) {

        // the colour each place in the sequence has to be, 0 means no colour picked yet.
        char[] sequence = new char[sequenceLength];

        for (int i = 0; i < originalWord.length(); i++) {

            char currLetter = originalWord.charAt(i);

            // unknown colour so it can match anything.
            if (currLetter == '?') {
                continue;
            }

            // the place in the sequence this letter lands on once the sequence repeats.
            int sequenceIndex = i % sequenceLength;

            if (sequence[sequenceIndex] == 0) {

                // first time this place has been used so it takes this colour.
                sequence[sequenceIndex] = currLetter;
            } else if (sequence[sequenceIndex] != currLetter) {

                // this place is already a different colour.
                return false;
            }
        }

        return true;
    }

    public static List<String> partOneTest() {

        List<String> inputList = new ArrayList<>();
        // expected per word: 3, 2, 5, 4, 1, 1 -> total 16.
        inputList.add("rgbrgbrgbr");
        inputList.add("?rv");
        inputList.add("o??v???y");
        inputList.add("??bg?v??");
        inputList.add("??b?????");
        inputList.add("???");
        return inputList;
    }

    public static void main(String[] args) throws IOException {
        Path file = Path.of("2026/day_4/input.txt");
        utils helper = new utils(file);

        System.out.println("Day 4 - Part One (test) -> " + partOne(partOneTest()));
        System.out.println("Day 4 - Part One -> " + partOne(helper.readInputs()));
        System.out.println("Day 4 - Part Two (test) -> " + partTwo(partOneTest()));
        System.out.println("Day 4 - Part Two -> " + partTwo(helper.readInputs()));
    }
}
