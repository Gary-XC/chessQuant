package com.chess.engine.pieces;

import java.util.Collection;

import com.chess.engine.Team;
import com.chess.engine.board.Board;
import com.chess.engine.board.Move;

public abstract class Piece {

    protected final int piecePos; // position of pieces
    protected final Team pieceTeam;

    Piece(final int piecePos, final Team pieceTeam){
        this.piecePos = piecePos;
        this.pieceTeam = pieceTeam;
    }

    public Team getTeam() {
        return this.pieceTeam;
    }

    public abstract Collection<Move> legalMoves(final Board board); //returning a list of legal moves for each piece

}
