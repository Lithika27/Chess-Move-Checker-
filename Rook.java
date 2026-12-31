
class Rook extends ChessPiece {

    @Override
    boolean canMove(String start, String end) {

        if (!validSquare(start) || !validSquare(end)) {
            return false;
        }

        int x1 = getColumn(start);
        int y1 = getRow(start);

        int x2 = getColumn(end);
        int y2 = getRow(end);

        return (x1 == x2 || y1 == y2)
                && !(x1 == x2 && y1 == y2);
    }
}
