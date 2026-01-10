package com.aoc.global.code;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Puzzle4 {
    public static void main(String[] args) throws IOException {
//       List<String> lines=  FileUtility.readFile("src/SampleInput_puzzle2.txt");
        List<String> lines=  FileUtility.readFile("src/puzzle-3.txt");

        for(String line : lines){
            String[] range = line.split(",");
            Set<Long> list = new HashSet<>();
            for(String r : range){
                String[] endVals = r.split("-");
                System.out.println("range:" + r);

                long start = Long.parseLong(endVals[0]);
                long end = Long.parseLong(endVals[1]);
                long curr = start;

                while(curr <= end && curr >=start){
                    String str = String.valueOf(curr);
                    int l = str.length();
                    for(int i=1; i<=l/2; i++){
                        if(str.equals(str.substring(0, i).repeat(l/i))) {
                            list.add(curr);
                        }
                    }
                    curr++;

                }

                System.out.println("Range:" + r + " valid count:" + list );
            }

            long total = 0;
            for(long i : list){
                total = total +i ;
            }

            System.out.println(" valid count:" + list + " total:" + total);

        }
    }
}
