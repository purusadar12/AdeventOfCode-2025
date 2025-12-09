package com.aoc.global.code;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static com.aoc.global.code.FileUtility.readFile;

/**
 * Solution for https://adventofcode.com/2025/day/1
 * Sample input:
 *
 * Following these rotations would cause the dial to move as follows:
 *
 * The dial starts by pointing at 50.
 * The dial is rotated L68 to point at 82.
 * The dial is rotated L30 to point at 52.
 * The dial is rotated R48 to point at 0.
 * The dial is rotated L5 to point at 95.
 * The dial is rotated R60 to point at 55.
 * The dial is rotated L55 to point at 0.
 * The dial is rotated L1 to point at 99.
 * The dial is rotated L99 to point at 0.
 * The dial is rotated R14 to point at 14.
 * The dial is rotated L82 to point at 32.
 *
 * Sample Input:
 * L68
 * L30
 * R48
 * L5
 * R60
 * L55
 * L1
 * L99
 * R14
 * L82
 *
 * Because the dial points at 0 a total of three times during this process, the password in this example is 3.
 */

public class Puzzle1 {

    private final static int start = 0;
    private final static int end = 99;

    public static void main(String[] args) throws IOException{
        int start = 50;
        int zeroCounter = 0;

        List<String> lines = readFile("src/puzzle-1.txt");

         for(String line : lines) {
             System.out.print("Line: " + line + "-->");
             String c = line.substring(0,1);
             int value = Integer.parseInt(line.replaceAll("[^0-9]", ""));
             int result = Direction.valueOf(c).getDirection() * value;
             System.out.print("Line: " + result);

             start = (start + result)%100;
             if(start <0 ){
                 start = 100 +start;
             }
             zeroCounter = start == 0? zeroCounter+1 : zeroCounter;
             System.out.print(" zeroCounter=" + zeroCounter);
            System.out.println("new start=" + start);
         }
            System.out.println("Total count of zeros =" + zeroCounter);
    }

}
