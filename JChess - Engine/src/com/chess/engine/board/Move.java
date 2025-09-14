package com.chess.engine.board;

import com.chess.engine.pieces.Piece;

public abstract class Move {

    final Board board;
    final Piece movedPiece;
    final int destinationCor;

    private Move(final Board board, final Piece movedPiece, final int destinationCor){
        this.board = board;
        this.movedPiece = movedPiece;
        this.destinationCor = destinationCor;
    }

    public static final class MajorMove extends Move {
        public MajorMove(final Board board, final Piece movedPiece, final int destinationCor) {
            super(board, movedPiece, destinationCor);
        } 
    }

    public static final class AttackMove extends Move {

        final Piece attackedPiece;

        public AttackMove(final Board board, final Piece movedPiece, final int destinationCor, final Piece attackedPiece) {
            super(board, movedPiece, destinationCor);
            this.attackedPiece = attackedPiece;
        }
    }



}
