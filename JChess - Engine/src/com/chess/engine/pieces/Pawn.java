package com.chess.engine.pieces;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.chess.engine.Team;
import com.chess.engine.board.Board;
import com.chess.engine.board.BoardUtils;
import com.chess.engine.board.Move;

public class Pawn extends Piece{

    private final static int[] PAWN_MOVE_COR = {8};

    Pawn(int piecePos, final Team pieceTeam) {
        super(piecePos, pieceTeam);
    }

    @Override
    public Collection<Move> legalMoves(final Board board) {

        final List<Move> legalMoves = new ArrayList<>();

        for (final int candidateCorOffset: PAWN_MOVE_COR) {
            final int destinationCor = this.piecePos + (this.getTeam().getDirection() * candidateCorOffset); 
            // if the piece is white, then it would get multiplied by -1, making sure that the pawn moves in the correct direction, 
            // otherwise then it continues as normal

            if(!BoardUtils.isValidCor(destinationCor)) {
                continue;
            }

            if(candidateCorOffset == 8 && board.getTile(destinationCor).isTileOccupied()) {
                legalMoves.add(new Move.MajorMove(board, this, destinationCor));
            }

        }


        return legalMoves;
    }

}
