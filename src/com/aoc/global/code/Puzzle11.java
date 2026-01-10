package com.aoc.global.code;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class Puzzle11 {
    public static void main(String[] args) throws IOException {
//        List<String> input = FileUtility.readFile("src/SampleInput11.txt");
        List<String> input = FileUtility.readFile("src/input11.txt");
        long[] results = new long[input.get(0).length()];
        String[] lastLine = input.get(input.size()-1).split("\\s+");

        for(int i =0; i< input.size()-1; i++) {
            String line = input.get(i).trim();
            String [] str = line.split("\\s+");
            for (int j = 0; j < str.length; j++) {
                String s = str[j].trim();
                if(lastLine[j].trim().equalsIgnoreCase("+")) {
                    results[j] += Long.parseLong(s);
                }else if(lastLine[j].trim().equalsIgnoreCase("*")) {
                    results[j] = (results[j] == 0 ? 1: results[j]) * Long.parseLong(s);
                }
            }

        }
        long total = 0;
        for (long res : results){
            total += res;
        }
        System.out.println("Total: " + total );
    }
}
