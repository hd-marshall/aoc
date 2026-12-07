package day_7;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import utils.utils;

public class LavaFlows {

    private static HashMap<String, String> parseInput(List<String> inputList) {

        HashMap<String, String> parsedMap = new HashMap<>();

        // loop the input list given.
        for (int i = 0; i < inputList.size(); i++) {
            String[] currString = inputList.get(i).split(" ");

            // find the unique identifies 
            boolean isBetween = (currString[1] + currString[2]).equals("isbetween");
            boolean isFrom = (currString[1] + currString[3]).equals("isfrom");
            boolean isAt = (currString[1] + currString[2]).equals("isat");

            // creates "between GHDTJ and PMQCW".
            if (isBetween) {
                parsedMap.put(currString[0], String.join(" ", Arrays.copyOfRange(currString, 2, currString.length)));
            }

            // creates "+208,+133 from TVW".
            if (isFrom) {
                parsedMap.put(currString[0], String.join(" ", Arrays.copyOfRange(currString, 2, currString.length)));
            }
            
            // creates "184,54".
            if (isAt) {
                parsedMap.put(currString[0], currString[3]);
            }
        }

        return parsedMap;
    }

    private static int[] parsePair(String text) {

        int[] parsedPair = new int[2];
        String[] parts = text.split(",");

        // extract the coord pair that is currently a string.
        parsedPair[0] = Integer.parseInt(parts[0].trim());
        parsedPair[1] = Integer.parseInt(parts[1].trim());

        return parsedPair;
    }

    private static int[] findLocation(String name, HashMap<String, String> inputMap) {
        int[] coordPair = new int[2];
        String[] words = inputMap.get(name).split(" ");

        // words length is 1 when its a "is at".
        if (words.length == 1) {
            return parsePair(words[0]);
        }

        // calc the middle of the two coords.
        if (words[0].equals("between")) {
            int[] first = findLocation(words[1], inputMap);
            int[] second = findLocation(words[3], inputMap);
            coordPair[0] = (first[0] + second[0]) / 2;
            coordPair[1] = (first[1] + second[1]) / 2;
            return coordPair;
        }

        // calc the offset the first coord to the second coord.
        int[] offset = parsePair(words[0]);
        int[] start = findLocation(words[2], inputMap);
        coordPair[0] = start[0] + offset[0];
        coordPair[1] = start[1] + offset[1];
        return coordPair;
    }

    private static String partOne(HashMap<String, String> inputMap) {
        int[] shovel = findLocation("SHOVEL", inputMap);
        return shovel[0] + "," + shovel[1];
    }

    public static void main(String[] args) throws IOException {
        Path file = Path.of("2026/day_7/input.txt");
        utils helper = new utils(file);
        List<String> inputList = helper.readInputs();

        HashMap<String, String> inputMap = parseInput(inputList);

        System.out.println("Part one: " + partOne(inputMap));
    }
}
