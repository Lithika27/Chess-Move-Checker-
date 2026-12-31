
class Bishop extends ChessPiece {

    @Override
    boolean canMove(String start, String end) {

        if (!validSquare(start) || !validSquare(end)) {
            return false;
        }

        int x1 = getColumn(start);
        int y1 = getRow(start);

        int x2 = getColumn(end);
        int y2 = getRow(end);

        return Math.abs(x2 - x1) == Math.abs(y2 - y1)
                && !(x1 == x2 && y1 == y2);
    }
}
