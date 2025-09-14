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

public class Queen extends Piece{
    // is the same legal moves of combining the legal moves of both a rook and a bishop

    private final static int[] QUEEN_MOVE_COR = {-9, -8, -7, -1, 1, 7, 8, 9};
    // the vector move coordinates are the the union of Bishop and Rook move vectors

    Queen(int piecePos, Team pieceTeam) {
        super(piecePos, pieceTeam);
    }

    @Override
    public Collection<Move> legalMoves(final Board board) {
        final List<Move> legalMoves = new ArrayList<>();

        for (final int candidateCorOffset: QUEEN_MOVE_COR) {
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

    private static boolean firstColExclusion(final int currPos, final int candidateOffset){
        return BoardUtils.FIRST_COL[currPos] && (candidateOffset == -9 || candidateOffset == -1 || candidateOffset == 7);
    }

    private static boolean eighthColExclusion(final int currPos, final int candidateOffset){
        return BoardUtils.FIRST_COL[currPos] && (candidateOffset == -7 || candidateOffset == 1 || candidateOffset == 9);
    }

}
