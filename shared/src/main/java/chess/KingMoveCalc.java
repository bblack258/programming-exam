package chess;

import java.util.List;

/**
 * Child class to extend MoveCalc for Kings
 */

public class KingMoveCalc extends MoveCalc {

    public KingMoveCalc(ChessBoard board, ChessPosition startPosition, List<ChessMove> legalMoves) {
        super(board, startPosition, legalMoves);
    }

    public void moveKing() {
        if (startPosition.getRow() + 1 <= 8 && notBlocked(new ChessPosition(startPosition.getRow() + 1,
                startPosition.getColumn()))) {
            legalMoves.add(new ChessMove(startPosition, new ChessPosition(startPosition.getRow() + 1,
                    startPosition.getColumn()), null));
        }
        if (startPosition.getRow() - 1 > 0 && notBlocked(new ChessPosition(startPosition.getRow() - 1,
                startPosition.getColumn()))) {
            legalMoves.add(new ChessMove(startPosition, new ChessPosition(startPosition.getRow() - 1,
                    startPosition.getColumn()), null));
        }
        if (startPosition.getColumn() + 1 <= 8 && notBlocked(new ChessPosition(startPosition.getRow(),
                startPosition.getColumn() + 1))) {
            legalMoves.add(new ChessMove(startPosition, new ChessPosition(startPosition.getRow(),
                    startPosition.getColumn() + 1), null));
        }
        if (startPosition.getColumn() - 1 > 0 && notBlocked(new ChessPosition(startPosition.getRow(),
                startPosition.getColumn() - 1))) {
            legalMoves.add(new ChessMove(startPosition, new ChessPosition(startPosition.getRow(),
                    startPosition.getColumn() - 1), null));
        }
        if (startPosition.getRow() + 1 <= 8 && startPosition.getColumn() + 1 <= 8 && notBlocked(new ChessPosition(
                startPosition.getRow() + 1, startPosition.getColumn() + 1))) {
            legalMoves.add(new ChessMove(startPosition, new ChessPosition(startPosition.getRow() + 1,
                    startPosition.getColumn() + 1), null));
        }
        if (startPosition.getRow() + 1 <= 8 && startPosition.getColumn() - 1 > 0 && notBlocked(new ChessPosition(
                startPosition.getRow() + 1, startPosition.getColumn() - 1))) {
            legalMoves.add(new ChessMove(startPosition, new ChessPosition(startPosition.getRow() + 1,
                    startPosition.getColumn() - 1), null));
        }
        if (startPosition.getRow() - 1 > 0 && startPosition.getColumn() + 1 <= 8 && notBlocked(new ChessPosition(
                startPosition.getRow() - 1, startPosition.getColumn() + 1))) {
            legalMoves.add(new ChessMove(startPosition, new ChessPosition(startPosition.getRow() - 1,
                    startPosition.getColumn() + 1), null));
        }
        if (startPosition.getRow() - 1 > 0 && startPosition.getColumn() - 1 > 0 && notBlocked(new ChessPosition(
                startPosition.getRow() - 1, startPosition.getColumn() - 1))) {
            legalMoves.add(new ChessMove(startPosition, new ChessPosition(startPosition.getRow() - 1,
                    startPosition.getColumn() - 1), null));
        }
    }
}
