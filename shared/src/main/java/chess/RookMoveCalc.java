package chess;

import java.util.List;

/**
 * Child class to extend MoveCalc for Rooks
 */

public class RookMoveCalc extends MoveCalc {
    public RookMoveCalc(ChessBoard board, ChessPosition startPosition, List<ChessMove> legalMoves) {
        super(board, startPosition, legalMoves);
    }
}
