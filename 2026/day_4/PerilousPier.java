package day_4;

import utils.utils;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PerilousPier {
    
    public static Integer partOne(List<String> stringList) {
        Integer totalCost = 0;
    
        List<Character> inputSequenceIndex = new ArrayList<>();

        for (int i = 0; i < stringList.size(); i++) {
            for (int j = 0; j < stringList.get(i).length(); j++) {

                inputSequenceIndex.add(stringList.get(i).charAt(j));
            }
        }

        return totalCost;
    }

    public static List<String> testCaseOne() {
        
        List<String> inputList = new ArrayList<>();
        inputList.add("o??v???y");
        return inputList;
    }

    public static void main(String[] args) throws IOException {
        Path file = Path.of("2026/day_4/input.txt");
        utils helper = new utils(file);

        boolean testing = true;
        List<String> inputList = new ArrayList<>();

        if (testing) {
            inputList = testCaseOne();
        } else {
            inputList = helper.readInputs();
        }

        System.out.println("Day 3 - Part One -> " + partOne(inputList));
    }
}
