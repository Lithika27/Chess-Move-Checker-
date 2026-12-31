
class King extends ChessPiece {

    @Override
    boolean canMove(String start, String end) {

        if (!validSquare(start) || !validSquare(end)) {
            return false;
        }

        int x1 = getColumn(start);
        int y1 = getRow(start);

        int x2 = getColumn(end);
        int y2 = getRow(end);

        int dx = Math.abs(x2 - x1);
        int dy = Math.abs(y2 - y1);

        return dx <= 1 && dy <= 1 && (dx + dy > 0);
    }
}
