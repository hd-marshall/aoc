package day_3;

import utils.utils;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.ArrayList;

public class FoggyForest {

    // PART ONE.
    public static Integer getSquares(List<List<Integer>> rowList) {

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

                    // width of the potential square.
                    int width = right - left;

                    // out of bounds check.
                    int bottomRow = i + width;
                    if (bottomRow >= rowList.size()) {
                        continue;
                    }

                    // get all x coords in bottomRow.
                    List<Integer> bottomList = rowList.get(bottomRow);

                    if (bottomList.contains(left) && bottomList.contains(right)) {
                        totalSquares += 1;
                    }
                }
            }
        }

        return totalSquares;
    }

    // PART TWO.
    public static Integer getRotatedSquares(List<List<Integer>> rowList, Integer gridWidth) {

        Integer totalSquares = 0;

        // loop y axis list.
        for (int i = 0; i < rowList.size(); i++) {

            // loop x axis list.
            for (int j = 0; j < rowList.get(i).size(); j++) {

                Integer x = rowList.get(i).get(j);
                Integer y = i;

                // create x vector.
                for (int dx = 1; dx < gridWidth; dx++) {
                    // create y vector.
                    for (int dy = 1; dy < rowList.size(); dy++) {

                        // check the new coords are inbounds.
                        boolean isDxInbounds = x + dx >= 0 && x + dx < gridWidth;
                        boolean isDyInbounds = y + dy >= 0 && y + dy < rowList.size();

                        if (isDxInbounds && isDyInbounds) {

                            // second corner: start + vector.
                            boolean secondCorner = hasTree(rowList, x + dx, y + dy);
                            // third corner: second corner + turned vector.
                            boolean thirdCorner = hasTree(rowList, x + dx - dy, y + dy + dx);
                            // fourth corner: start + turned vector.
                            boolean fourthCorner = hasTree(rowList, x - dy, y + dx);

                            if (secondCorner && thirdCorner && fourthCorner) {

                                totalSquares++;
                            }
                        }
                    }
                }
            }
        }

        // get squares and rotated squares.
        return getSquares(rowList) + totalSquares;
    }

    private static boolean hasTree(List<List<Integer>> rowList, int x, int y) {
        return y >= 0 && y < rowList.size() && rowList.get(y).contains(x);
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

        Integer gridWidth = inputList.get(0).length();

        System.out.println("Day 3 - Part One -> " + getSquares(rowList));
        System.out.println("Day 3 - Part Two -> " + getRotatedSquares(rowList, gridWidth));
    }
}