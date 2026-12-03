package day_3;

import utils.utils;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.ArrayList;

public class FoggyForest {

    public static Integer getSquares(List<List<Integer>> rowList, boolean symSquares) {

        Integer totalSquares = 0;

        for (int i = 0; i < rowList.size(); i++) {

            // get all x coords in the same row.
            List<Integer> intList = rowList.get(i);

            // loop the x coords list picking a x coord.
            for (int j = 0; j < intList.size(); j++) {

                // loop the x coords list picking a bigger x coord then the current.
                for (int k = j + 1; k < intList.size(); k++) {

                    // top left x coord.
                    int left = intList.get(j);
                    // top right x coord.
                    int right = intList.get(k);

                    // width of the potential sqaure.
                    int width = right - left;

                    // out of bounds check.
                    int bottomRowWidth = i + width;
                    if (bottomRowWidth >= rowList.size()) {
                        continue;
                    }

                    // get all x coords in bottomRow.
                    List<Integer> bottomList = rowList.get(bottomRowWidth);

                    if (bottomList.contains(left) && bottomList.contains(right)) {
                        totalSquares += 1;
                    }

                    if (symSquares) {
                        totalSquares += partTwo(left, width, bottomList);
                    }
                }
            }
        }

        return totalSquares;
    }

    public static Integer partTwo(Integer left, Integer width, List<Integer> bottomList) {
        
        Integer totalSquares = 0;

        for (int i = 0; i < bottomList.size(); i++) {

            Integer bottomXCoord = bottomList.get(i);

            if (bottomXCoord + width < bottomList.size()) {
                if (bottomList.contains(left) && bottomList.contains(left + width)) {
                    totalSquares += 1;
                }
            } 
        }

        return totalSquares;
    }

    public static void main(String[] args) throws IOException {
        Path file = Path.of("2026/day_3/input.txt");
        utils helper = new utils(file);
        List<String> inputList = helper.readInputs();

        // 2d list that holds all the x -> all y values.
        List<List<Integer>> rowList = new ArrayList<>();

        for (int i = 0; i < inputList.size(); i++) {

            // y value list.
            List<Integer> intList = new ArrayList<>();
            for (int j = 0; j < inputList.get(i).length(); j++) {

                if (inputList.get(i).charAt(j) == '#') {

                    intList.add(j);
                }
            }
            // add y values in x row.
            rowList.add(intList);
        }

        boolean symSquares = true;
        System.out.println("Day 3 - Part One -> " + getSquares(rowList, !symSquares));

        System.out.println("Day 3 - Part Two -> " + getSquares(rowList, symSquares));
    }
}