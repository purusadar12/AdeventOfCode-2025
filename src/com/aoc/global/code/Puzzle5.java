package com.aoc.global.code;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Puzzle5 {
    public static void main(String[] args) throws IOException {
//        List<String> lines = FileUtility.readFile("src/SampleInput_5.txt");
        List<String> lines = FileUtility.readFile("src/puzzle_5.txt");
        List<Integer> list = new ArrayList<>();
        for(String line : lines){
            int maxFirst = 0;
            int maxFirstIndex = 0;
            int maxSecond = 0;
            System.out.println(line);
            for(int i=0; i<line.length()-1; i++){
                int c = Integer.parseInt(String.valueOf(line.charAt(i)));
                if(c>maxFirst){
                    maxFirst = c;
                    maxFirstIndex = i;
                }
            }

            for(int j = maxFirstIndex + 1; j < line.length(); j++){
                int c = Integer.parseInt(String.valueOf(line.charAt(j)));
                if(c>maxSecond){
                    maxSecond = c;
                }
            }
            list.add((maxFirst *10) + maxSecond);

        }

        int total = 0;
        for(int i: list){
            total = total + i;
        }
        System.out.println(list + " Total: " + total);
    }
}
