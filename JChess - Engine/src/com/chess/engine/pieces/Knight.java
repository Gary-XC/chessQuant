package com.chess.engine.pieces;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import com.google.common.collect.ImmutableList;

import com.chess.engine.Team;
import com.chess.engine.board.Board;
import com.chess.engine.board.BoardUtils;
import com.chess.engine.board.Move;
import com.chess.engine.board.Tile;


public class Knight extends Piece{

    private final static int[] KNIGHT_MOVE_COR = {-17, -15, -10, -6, 6, 10, 15, 17}; 
    // 8 moves max in perfect coordinates (or perfect circumstances without going off the board or a piece in the way)
    // to be fully looped over

    Knight(int piecePos, final Team pieceTeam) {
        super(piecePos, pieceTeam);
    }

    @Override
    public Collection<Move> legalMoves(final Board board) {

        final List<Move> legalMoves = new ArrayList<>();
        
        for(final int currentCandidate: KNIGHT_MOVE_COR) {

            final int destinationCor = this.piecePos + currentCandidate; // applying the offset(knightMoveCor) to the current position

            if(BoardUtils.isValidCor(destinationCor)) {

                if(firstColExclusion(this.piecePos, currentCandidate) || secondColExclusion(this.piecePos, currentCandidate) || seventhColExclusion(this.piecePos, currentCandidate) || eighthColExclusion(this.piecePos, currentCandidate)) {
                    continue;
                }

                final Tile destinationTile = board.getTile(destinationCor);

                if(!destinationTile.isTileOccupied()) {
                    legalMoves.add(new Move.MajorMove(board, this, destinationCor));
                }
                else {
                    final Piece pieceAtLocation = destinationTile.getPiece();
                    final Team pieceTeam = pieceAtLocation.getTeam();

                    if(this.pieceTeam != pieceTeam){
                        legalMoves.add(new Move.AttackMove(board, this, destinationCor, pieceAtLocation));
                    }
                }
            }
        }

        return ImmutableList.copyOf(legalMoves);
    }

    private static boolean firstColExclusion(final int currPos, final int candidateOffset) {
        return BoardUtils.FIRST_COL[currPos] && (candidateOffset == -17 || candidateOffset == -10 || candidateOffset == 6 || candidateOffset == 15);
        // firstCol is an array of booleans of size 64, with all values in the first column would be set to true (a1-a8) and others would be set to false
        // all offsets where the rule doesn't work
    }

    private static boolean secondColExclusion(final int currPos, final int candidateOffset) {
        return BoardUtils.SECOND_COL[currPos] && (candidateOffset == -10 || candidateOffset == 6);
    }

    private static boolean seventhColExclusion(final int currPos, final int candidateOffset) {
        return BoardUtils.SEVENTH_COL[currPos] && (candidateOffset == -6 || candidateOffset == 10);
    }

    private static boolean eighthColExclusion(final int currPos, final int candidateOffset) {
        return BoardUtils.EIGHTH_COL[currPos] && (candidateOffset == -15 || candidateOffset == -6 || candidateOffset == 10 || candidateOffset == 17);
    }



}
