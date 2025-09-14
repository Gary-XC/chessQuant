package com.chess.engine.board;

import com.chess.engine.pieces.Piece;

import java.util.HashMap;
import java.util.Map;

import com.google.common.collect.ImmutableMap;

public abstract class Tile {
    protected final int tileCor; 
    //once the int is set in the constructor it can't be changed again(final), and it can only be accessed by this files subclasses(protected)

    private static final Map<Integer, EmptyTile> EMPTY_TILES_CACHE = createAllPossibleEmptyTiles();

    private static Map<Integer, com.chess.engine.board.Tile.EmptyTile> createAllPossibleEmptyTiles() {
        final Map<Integer, EmptyTile> emptyTileMap = new HashMap<>();

        for (int i = 0; i < BoardUtils.TILES_NUM; i++) { // 64 tiles in total
            emptyTileMap.put(i, new EmptyTile(i));
        }

        return ImmutableMap.copyOf(emptyTileMap); 
        // map - container of all the empty tiles, or possible movements of the pieces, have to return a copy of the map that can't be changed by users
    }

    public static Tile createTile(final int tileCor, final Piece piece) {
        return piece != null ? new OccupiedTile(tileCor, piece) : EMPTY_TILES_CACHE.get(tileCor);
        // if the current tile has a piece on it, then return that it is an occupied piece,
        // and if it doesn't have a piece, then it's known that its a empty tile 
    }


    private Tile(int tileCor) {
        this.tileCor = tileCor;
    }
    

    public abstract boolean isTileOccupied();

    public abstract Piece getPiece();

    public static final class EmptyTile extends Tile{
        EmptyTile(final int coord){
            super(coord);
        }
        @Override
        public boolean isTileOccupied() {
            return false;
        }
        @Override
        public Piece getPiece() {
            return null;
        }
    }

    public static final class OccupiedTile extends Tile {
        private final Piece pieceOnTile;

        OccupiedTile(int tileCor, final Piece pieceOnTile){
            super(tileCor);
            this.pieceOnTile = pieceOnTile;
        }

        @Override
        public boolean isTileOccupied() {
            return true;
        }

        @Override
        public Piece getPiece() {
            return this.pieceOnTile;
        }
        
    }
}
