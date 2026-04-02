package py.natwest.assignment.service.implementations;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import py.natwest.assignment.model.dto.Point;
import py.natwest.assignment.model.enums.Direction;
import py.natwest.assignment.model.request.ProbeMoveRequest;
import py.natwest.assignment.model.response.MoveProbeResponse;
import py.natwest.assignment.service.interfaces.ProbeService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProbeServiceImpl implements ProbeService {

    private static final Logger log = LoggerFactory.getLogger(ProbeServiceImpl.class);

    @Override
    public MoveProbeResponse moveProbe(ProbeMoveRequest moveRequest) {
        var grid = constructGrid(moveRequest.numCols(), moveRequest.numRows(), moveRequest.obstacles());
        log.info("Grid Created: {}", Arrays.deepToString(grid));

        var currentRow = moveRequest.startingRowIdx();
        var currentCol = moveRequest.startingColIdx();
        var currentDir = moveRequest.startingDirection();
        var visited = new ArrayList<Point>();
        var stopped = false;

        if (grid[currentRow][currentCol] == 1) {
            log.info("Probe is starting at an obstacle, Can't move");
            stopped = true;
        } else {
            visited.add(new Point(currentCol, currentRow));
            for (char command : moveRequest.commands().toCharArray()) {
                log.info("Executing Command: {}", command);

                if (stopped) break;

                switch (command) {
                    case 'L' -> {
                        currentDir = currentDir.moveLeft();
                        log.info("Turned Left, new direction: {}", currentDir);
                    }
                    case 'R' -> {
                        currentDir = currentDir.moveRight();
                        log.info("Turned Right, new direction: {}", currentDir);
                    }
                    case 'F' -> {
                        var next = move(currentRow, currentCol, currentDir, true);

                        if (isValid(next.row(), next.col(), grid)) {
                            currentRow = next.row();
                            currentCol = next.col();
                            visited.add(new Point(currentCol, currentRow));
                        } else {
                            stopped = true;
                        }
                    }
                    case 'B' -> {
                        var next = move(currentRow, currentCol, currentDir, false);

                        if (isValid(next.row(), next.col(), grid)) {
                            currentRow = next.row();
                            currentCol = next.col();
                            visited.add(new Point(currentCol, currentRow));
                        } else {
                            stopped = true;
                        }
                    }
                    default -> throw new IllegalStateException("Unexpected value: " + command);
                }
            }
        }

        log.info("Probe was able to visit {} points", visited.size());
        return new MoveProbeResponse(
                Arrays.deepToString(grid),
                currentRow,
                currentCol,
                currentDir,
                visited,
                stopped
        );
    }

    private int[][] constructGrid(Integer col, Integer row, List<Point> obstacles) {
        var grid = new int[row][col];

        for (var item : obstacles) {
            grid[item.row()][item.col()] = 1; // Add obstacles to the grid
        }

        return grid;
    }

    private boolean isValid(int row, int col, int[][] grid) {
        log.info("Checking boundary before committing move at row: {}, col: {}", row, col);
        var result = row >= 0 &&
                col >= 0 &&
                row < grid.length &&
                col < grid[0].length &&
                grid[row][col] != 1;

        log.info("Boundary check result: {}", result ? "Validations passed, continuing to next move" : "Obstacle hit");
        return result;
    }

    private Point move(int row, int col, Direction dir, boolean forward) {
        int newRow = row;
        int newCol = col;

        switch (dir) {
            case NORTH -> newRow += forward ? -1 : 1;
            case SOUTH -> newRow += forward ? 1 : -1;
            case EAST -> newCol += forward ? 1 : -1;
            case WEST -> newCol += forward ? -1 : 1;
        }

        return new Point(newCol, newRow);
    }
}
