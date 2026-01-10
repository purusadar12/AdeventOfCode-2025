package com.aoc.global.code;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Puzzle6 {
    public static void main(String[] args) throws IOException {
//        List<String> lines = FileUtility.readFile("src/SampleInput_5.txt");
        List<String> lines = FileUtility.readFile("src/puzzle_5.txt");
        List<Long> list = new ArrayList<>();
        for(String line : lines){
            int[] max = new int[12];
            int[] maxIndex = new int[12];
            System.out.println(line);
            for(int j=0; j<12; j++) {
                int startIndex = (j == 0) ? 0 : maxIndex[j - 1] + 1;
                for (int i = startIndex; i < line.length()-(12-j)+1; i++) {
                    int c = Integer.parseInt(String.valueOf(line.charAt(i)));
                    if (c > max[j]) {
                        max[j] = c;
                        maxIndex[j] = i;
                    }
                }
            }

            long total = 0;
            for(int m: max){
                total = total *10 + m;
            }

            list.add(total);

        }

        long total = 0;
        for(long i: list){
            total = total + i;
        }
        System.out.println(list + " Total: " + total);
    }
}
