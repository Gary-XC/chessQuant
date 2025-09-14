package com.chess.engine.board;

import javax.management.RuntimeErrorException;

public class BoardUtils {

    public static final boolean[] FIRST_COL = initColumn(0);
    public static final boolean[] SECOND_COL = initColumn(1);
    public static final boolean[] SEVENTH_COL = initColumn(6);
    public static final boolean[] EIGHTH_COL = initColumn(7);

    public static final int TILES_NUM = 64;
    public static final int TILES_PER_ROW = 8;

    private BoardUtils() {
        throw new RuntimeErrorException(null, "Cannot be instantiated");
    }

    private static boolean[] initColumn(int colNum) {
        final boolean[] column = new boolean[TILES_NUM];

        do {
            column[colNum] = true;
            colNum += TILES_PER_ROW;
        } while(colNum < TILES_NUM);

        return column;
    }

    public static boolean isValidCor(final int coord) {
        return coord >= 0 && coord < TILES_NUM; 
        // checks to see if after offset is applied, the coordinates are still in bounds
    }

}
