package ru.job4j.chess.figures.black;

import org.junit.jupiter.api.Test;
import ru.job4j.chess.ImpossibleMoveException;
import ru.job4j.chess.figures.Cell;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BishopBlackTest {

    @Test
    void whenPositionThenReturnSameCell() {
        Cell startCell = Cell.C1;
        BishopBlack bishop = new BishopBlack(startCell);
        assertThat(bishop.position()).isEqualTo(startCell);
    }

    @Test
    void whenCopyThenNewBishopHasCorrectPosition() {
        Cell startCell = Cell.C1;
        Cell destCell = Cell.G5;
        BishopBlack bishop = new BishopBlack(startCell);
        BishopBlack copiedBishop = (BishopBlack) bishop.copy(destCell);
        assertThat(copiedBishop.position()).isEqualTo(destCell);
    }

    @Test
    void whenWayFromC1ToG5ThenReturnArrayD2E3F4G5() {
        Cell startCell = Cell.C1;
        Cell destCell = Cell.G5;
        BishopBlack bishop = new BishopBlack(startCell);

        Cell[] expected = {Cell.D2, Cell.E3, Cell.F4, Cell.G5};
        Cell[] actual = bishop.way(destCell);

        assertThat(actual).containsExactly(expected);
    }

    @Test
    void whenWayFromC1ToH6ThenReturnArrayD2E3F4G5H6() {
        Cell startCell = Cell.C1;
        Cell destCell = Cell.H6;
        BishopBlack bishop = new BishopBlack(startCell);

        Cell[] expected = {Cell.D2, Cell.E3, Cell.F4, Cell.G5, Cell.H6};
        Cell[] actual = bishop.way(destCell);

        assertThat(actual).containsExactly(expected);
    }

    @Test
    void whenWayFromG5ToC1ThenReturnArrayF4E3D2C1() {
        Cell startCell = Cell.G5;
        Cell destCell = Cell.C1;
        BishopBlack bishop = new BishopBlack(startCell);

        Cell[] expected = {Cell.F4, Cell.E3, Cell.D2, Cell.C1};
        Cell[] actual = bishop.way(destCell);

        assertThat(actual).containsExactly(expected);
    }

    @Test
    void whenWayFromC1ToE3ThenReturnArrayD2E3() {
        Cell startCell = Cell.C1;
        Cell destCell = Cell.E3;
        BishopBlack bishop = new BishopBlack(startCell);

        Cell[] expected = {Cell.D2, Cell.E3};
        Cell[] actual = bishop.way(destCell);

        assertThat(actual).containsExactly(expected);
    }

    @Test
    void whenWayFromC1ToA3ThenReturnArrayB2A3() {
        Cell startCell = Cell.C1;
        Cell destCell = Cell.A3;
        BishopBlack bishop = new BishopBlack(startCell);

        Cell[] expected = {Cell.B2, Cell.A3};
        Cell[] actual = bishop.way(destCell);

        assertThat(actual).containsExactly(expected);
    }

    @Test
    void whenNotDiagonalThenThrowImpossibleMoveException() {
        Cell startCell = Cell.C1;
        Cell destCell = Cell.D3; // Не по диагонали
        BishopBlack bishop = new BishopBlack(startCell);

        ImpossibleMoveException exception = assertThrows(
                ImpossibleMoveException.class,
                () -> bishop.way(destCell)
        );

        assertThat(exception.getMessage())
                .isEqualTo(String.format("Could not way by diagonal from %s to %s",
                        startCell, destCell));
    }

    @Test
    void whenSameCellThenThrowImpossibleMoveException() {
        Cell startCell = Cell.C1;
        Cell destCell = Cell.C1; // Та же клетка
        BishopBlack bishop = new BishopBlack(startCell);

        ImpossibleMoveException exception = assertThrows(
                ImpossibleMoveException.class,
                () -> bishop.way(destCell)
        );

        assertThat(exception.getMessage())
                .isEqualTo(String.format("Could not way by diagonal from %s to %s",
                        startCell, destCell));
    }

    @Test
    void whenWayFromC1ToG5ThenCheckStepsCount() {
        Cell startCell = Cell.C1;
        Cell destCell = Cell.G5;
        BishopBlack bishop = new BishopBlack(startCell);

        Cell[] actual = bishop.way(destCell);

        assertThat(actual).hasSize(4);
    }

    @Test
    void whenWayFromC1ToH6ThenCheckLastCellIsDestination() {
        Cell startCell = Cell.C1;
        Cell destCell = Cell.H6;
        BishopBlack bishop = new BishopBlack(startCell);

        Cell[] actual = bishop.way(destCell);

        assertThat(actual[actual.length - 1]).isEqualTo(destCell);
    }
}