
abstract class ChessPiece {

    abstract boolean canMove(String start, String end);

    boolean validSquare(String square) {
        if (square == null || square.length() != 2) {
            return false;
        }

        char col = Character.toUpperCase(square.charAt(0));
        char row = square.charAt(1);

        return col >= 'A' && col <= 'H'
                && row >= '1' && row <= '8';
    }

    int getColumn(String square) {
        return Character.toUpperCase(square.charAt(0)) - 'A';
    }

    int getRow(String square) {
        return square.charAt(1) - '1';
    }
}
