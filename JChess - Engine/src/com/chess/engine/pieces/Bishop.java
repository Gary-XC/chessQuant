package com.chess.engine.pieces;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.chess.engine.Team;
import com.chess.engine.board.Board;
import com.chess.engine.board.BoardUtils;
import com.chess.engine.board.Move;
import com.chess.engine.board.Tile;
import com.google.common.collect.ImmutableList;

public class Bishop extends Piece{
    // rule of subtracting by seven and nine to get legal moves up and down

    private final static int[] BISHOP_MOVE_COR = {-9, -7, 7, 9};

    Bishop(int piecePos, Team pieceTeam) {
        super(piecePos, pieceTeam);
    }

    @Override
    public Collection<Move> legalMoves(final Board board) {
        final List<Move> legalMoves = new ArrayList<>();

        for (final int candidateCorOffset: BISHOP_MOVE_COR) {
            int destinationCor = this.piecePos;

            while (BoardUtils.isValidCor(destinationCor)) {

                if (firstColExclusion(destinationCor, candidateCorOffset) || eighthColExclusion(destinationCor, candidateCorOffset)) {
                    break;
                }

                destinationCor += candidateCorOffset;
                if (BoardUtils.isValidCor(candidateCorOffset)) {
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
                        break;
                    }
                }
            }
        }
        return ImmutableList.copyOf(legalMoves);
    }

    // positions where the 7, 9 rule falls apart
    private static boolean firstColExclusion(final int currPos, final int candidateOffset){
        return BoardUtils.FIRST_COL[currPos] && (candidateOffset == -9 || candidateOffset == 7);
    }

    private static boolean eighthColExclusion(final int currPos, final int candidateOffset){
        return BoardUtils.FIRST_COL[currPos] && (candidateOffset == -7 || candidateOffset == 9);
    }

}
