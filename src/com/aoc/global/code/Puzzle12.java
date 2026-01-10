package com.aoc.global.code;

import java.io.IOException;
import java.util.List;

public class Puzzle12 {
    public static void main(String[] args) throws IOException {
//        List<String> input = FileUtility.readFile("src/SampleInput11.txt");
        List<String> input = FileUtility.readFile("src/input11.txt");
        long[] results = new long[3000];
        String[] lastLine = input.get(input.size()-1).split("\\s+");
        String[][] numbers = new String[3000][30];
        int d = 0; int t=0;

        for(int i = 0; i < input.get(0).length(); i++) {
            String str = "";
            for(int j = 0; j < input.size()-1; j++){
                String line = input.get(j);
                char c = line.charAt(i);
                str += c;
            }
            if(str.isBlank()){
                d++;
                t=0;
                continue;
            }
            numbers[d][t++] = str;
        }

        System.out.println("Part 1: " + numbers);

        for(int i = 0; i < numbers.length; i++){
            long total = 0;

            for(int j = 0; j < numbers[i].length; j++){
                String str = numbers[i][j];
                if(str == null || str.isBlank()) continue;
                if(lastLine[i].trim().equals("+")){
                    total += Long.parseLong(str.trim());
                }else{
                    total = (total ==0 ? 1 : total) * Long.parseLong(str.trim());
                }
            }
            results[i] = total;
            System.out.println("Result " + i + ": " + total);

        }

        long z=0;
        for(long res : results){
            z+= res;
        }

        System.out.println("Part 2: " + z  );

    }
}
