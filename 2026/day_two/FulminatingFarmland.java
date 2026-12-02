package day_two;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Deque;
import java.util.Map;
import java.util.HashMap;

import utils.utils;

public class FulminatingFarmland {

    private static Integer partOne(HashMap<Character, Integer> colourMap, Deque<Character> charStack) {
        Integer totalDistance = 0;
        Character currColour = 'r';

        while (!charStack.isEmpty()) {
            Character nextColour = charStack.pop();

            Integer curr = colourMap.get(currColour);
            Integer next = colourMap.get(nextColour);

            if (next > curr) {
                totalDistance += next - curr;
            } else {
                totalDistance += (6 - curr) + next;
            }

            currColour = nextColour;
        }

        System.out.println("Part One -> Total Distance: " + totalDistance);
        return totalDistance;
    }

    private static Integer partTwo(HashMap<Character, Integer> colourMap, Deque<Character> charStack) {

    }
    public static void main(String[] args) throws IOException {
        Path file = Path.of("2026/day_two/input.txt");
        utils helper = new utils(file);
        Deque<Character> charStack = helper.readInputsCharStack();

        HashMap<Character, Integer> colourMap = new HashMap<>(Map.of(
            'r', 1,
            'o', 2,
            'y', 3,
            'g', 4,
            'b', 5,
            'v', 6
        ));

        partOne(colourMap, charStack);
        // partTwo(colourMap, charStack);
    }   
}
