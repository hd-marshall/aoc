package day_3;

import utils.utils;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;
import java.util.HashMap;
import java.util.List;

public class FoggyForest {

    public static void partOne(Map<Integer, Integer> coordsMap) {
        System.out.println(coordsMap);
    }

    public static void main(String[] args) throws IOException {
        Path file = Path.of("2026/day_3/input.txt");
        utils helper = new utils(file);
        List<String> inputList = helper.readInputs();
        
        Map<Integer, Integer> coordsMap = new HashMap<>();

        for (int i = 0; i < inputList.size(); i++) {
            for (int j = 0; j < inputList.get(i).length(); j++) {
                
                if (inputList.get(i).charAt(j) == '#') {
                    coordsMap.put(i, j);
                }
            }
        }

        partOne(coordsMap);
    }
}