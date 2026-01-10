package com.aoc.global.code;

import java.io.IOException;
import java.util.*;

public class Puzzle10 {

    public static void main(String[] args) throws IOException {
//        List<String> lines = FileUtility.readFile("src/SampleInput_9.txt");
        List<String> lines = FileUtility.readFile("src/puzzle9.txt");
        List<long[]> ranges = new ArrayList<>();
        Iterator<String> i = lines.iterator();
        long sum = 0l;
        while(i.hasNext()){

            String str = i.next();
            System.out.println("Reading line..."+ str);
            if (str.trim().isEmpty()) {
                break;
            }
            if(str.contains("-")){
                String[] vals = str.split("-");
                long[] nums = {Long.parseLong(vals[0]), Long.parseLong(vals[1])};
                long[] add = rangeSize(nums, ranges);
                ranges.add(add);
//                sum = sum + (nums[1] - nums[0]) + 1;
//                System.out.println("sum:" + sum);
            }
        }

        for(long[] r : ranges){
            if(r != null) {
                System.out.println("Final range: " + r[0] + "-" + r[1]  );
                sum = sum + (r[1] - r[0]) + 1;
            }
        }

        System.out.println("Count: " + sum);
    }

    private static long[] rangeSize(long[] range, List<long[]> ranges) {
        System.out.print(  "Checking range: " + range[0] + "-" + range[1] + " against existing ranges...");
        List<long[]> removeRanges = new ArrayList<>();

        for(long[] r : ranges){
            if(r==null) continue;

            if(range[0] >= r[0] && range[0] <= r[1]){
                range[0] = r[0];
                if(range[1] > r[1]){
                    range[1] = range[1];
                    removeRanges.add(r);
                    continue;
                }else if(range[1] <= r[1] ) {
                    range = null;
                    break;
                }
            } else if(range[0] <= r[0]){
                if(range[1] > r[0] && range[1] <= r[1]){
                    range[1] = r[1];
                    removeRanges.add(r);
                }else if(range[1] >= r[1]){
                    removeRanges.add(r);
                }
            }
        }
//        System.out.println("Adding range: " +  range!=null ? range[0] :0 + "-" + range!= null ? range[1]:0);
        ranges.removeAll(removeRanges);
        return range;
    }
}
