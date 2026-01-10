package com.aoc.global.code;

import java.io.IOException;
import java.util.*;

public class Puzzle9 {
    public static void main(String[] args) throws IOException {
//        List<String> lines = FileUtility.readFile("src/SampleInput_9.txt");
        List<String> lines = FileUtility.readFile("src/puzzle9.txt");
        List<long[]> ranges = new ArrayList<>();
        Iterator<String> i = lines.iterator();
        while(i.hasNext()){

            String str = i.next();
            System.out.println("Reading line..."+ str);
            if (str.trim().isEmpty()) {
                break;
            }
            if(str.contains("-")){
                String[] vals = str.split("-");
                long[] nums = {Long.parseLong(vals[0]), Long.parseLong(vals[1])};
                ranges.add(nums);
            }
        }

        int c = 0;
        while(i.hasNext()) {
            String str = i.next();
            long num = Long.parseLong(str);
            for(long[] range : ranges){
                if(num >= range[0] && num <= range[1]){
                    c++;
                    break;
                }
            }
        }
        System.out.println("Count: " + c);
    }
}
