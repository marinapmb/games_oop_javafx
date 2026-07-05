package ru.job4j.chess.figures.black;

import ru.job4j.chess.ImpossibleMoveException;
import ru.job4j.chess.figures.Cell;
import ru.job4j.chess.figures.Figure;

public class BishopBlack implements Figure {
    private final Cell position;

    public BishopBlack(final Cell ps) {
        position = ps;
    }

    @Override
    public Cell position() {
        return position;
    }

    @Override
    public Cell[] way(Cell dest) {
        if (!isDiagonal(position, dest)) {
            throw new ImpossibleMoveException(
                    String.format("Could not way by diagonal from %s to %s", position, dest)
            );
        }

        int deltaX = Integer.compare(dest.getX(), position.getX());
        int deltaY = Integer.compare(dest.getY(), position.getY());
        int steps = Math.abs(dest.getX() - position.getX());

        Cell[] result = new Cell[steps];
        for (int i = 1; i <= steps; i++) {
            int x = position.getX() + i * deltaX;
            int y = position.getY() + i * deltaY;
            Cell cell = Cell.findBy(x, y);
            if (cell == null) {
                throw new ImpossibleMoveException(
                        String.format("Invalid cell coordinates (%d, %d)", x, y)
                );
            }
            result[i - 1] = cell;
        }
        return result;
    }

    public boolean isDiagonal(Cell source, Cell dest) {
        return Math.abs(dest.getX() - source.getX()) == Math.abs(dest.getY() - source.getY())
                && !source.equals(dest);
    }

    @Override
    public Figure copy(Cell dest) {
        return new BishopBlack(dest);
    }
}