package py.natwest.assignment.model.response;

import py.natwest.assignment.model.dto.Point;
import py.natwest.assignment.model.enums.Direction;

import java.util.List;

public record MoveProbeResponse(
        String grid,
        int finalRow,
        int finalCol,
        Direction direction,
        List<Point> visited,
        boolean stopped
) {
}
