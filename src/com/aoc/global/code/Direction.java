package com.aoc.global.code;

public enum Direction {
    R,
    L;

    public int getDirection(){
        return this == R ? 1 : -1;
    }
}
