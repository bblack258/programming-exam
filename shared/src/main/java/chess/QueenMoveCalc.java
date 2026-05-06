package chess;

import java.util.List;

/**
 * Child class to extend MoveCalc for Queens
 */

public class QueenMoveCalc extends MoveCalc {

    public QueenMoveCalc(ChessBoard board, ChessPosition startPosition, List<ChessMove> legalMoves) {
        super(board, startPosition, legalMoves);
    }

    public void moveQueen() {
        moveDiagonal();
        moveStraight();
    }
}
