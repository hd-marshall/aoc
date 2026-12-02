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
        // always starts at the letter "r".
        Character currColour = 'r';

        while (!charStack.isEmpty()) {
            Character nextColour = charStack.pop();

            Integer curr = colourMap.get(currColour);
            Integer next = colourMap.get(nextColour);

            if (next > curr) {
                // r: 1 -> v: 6 = 5 distance
                totalDistance += next - curr;
            } else {
                // v: 6 -> r: 1 = (6 - 6) + 1 distance
                totalDistance += (6 - curr) + next;
            }

            // next colour will be popped on a new iteration.
            currColour = nextColour;
        }

        System.out.println("Part One -> Total Distance: " + totalDistance);
        return totalDistance;
    }

    private static Integer partTwo(HashMap<Character, Integer> colourMap, Deque<Character> charStack) {
        HashMap<Character, Integer> colourCount = new HashMap<>();

        while (!charStack.isEmpty()) {
            Character currColour = charStack.pop();

            colourCount.merge(currColour, 1, Integer::sum);
        }

        Integer totalDistance = 0;
        // "r" count * 6 as we start on r.
        totalDistance += colourCount.get('r') * 6;
        // there is no b in my inputs.
        // move to the next furthest letter and complete the same.
        totalDistance += (colourCount.get('v') - 1) * 6 + 5;
        totalDistance += (colourCount.get('g') - 1) * 6 + 4;
        totalDistance += (colourCount.get('y') - 1) * 6 + 5;
        totalDistance += (colourCount.get('o') - 1) * 6 + 5;

        System.out.println("Part Two -> Total Distance: " + totalDistance);
        return totalDistance;
    }
    public static void main(String[] args) throws IOException {
        Path file = Path.of("2026/day_two/input.txt");
        utils helper = new utils(file);

        // map the colour to a value.
        HashMap<Character, Integer> colourMap = new HashMap<>(Map.of(
            'r', 1,
            'o', 2,
            'y', 3,
            'g', 4,
            'b', 5,
            'v', 6
        ));

        // each part pops the stack empty, so give each one its own fresh copy.
        partOne(colourMap, helper.readInputsCharStack());
        partTwo(colourMap, helper.readInputsCharStack());
    }   
}
