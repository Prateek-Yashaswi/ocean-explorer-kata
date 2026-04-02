package py.natwest.assignment.service.implementations;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import py.natwest.assignment.model.dto.Point;
import py.natwest.assignment.model.enums.Direction;
import py.natwest.assignment.model.request.ProbeMoveRequest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ProbeServiceImplTest {

    @InjectMocks
    private ProbeServiceImpl probeService;

    @Test
    @DisplayName("Zero Obstacle, Move Probe")
    void moveProbeNoObstacle() {
        var request = new ProbeMoveRequest(
                "FFBFRL",
                Direction.SOUTH,
                0,
                0,
                3,
                3,
                List.of()
        );

        var response = probeService.moveProbe(request);

        assertEquals(2, response.finalRow());
        assertEquals(0, response.finalCol());
        assertEquals(Direction.SOUTH, response.direction());
        assertFalse(response.stopped());

        assertEquals(5, response.visited().size());
        assertEquals(new Point(0, 0), response.visited().get(0));
    }

    @Test
    @DisplayName("Multiple Obstacles, Move Probe")
    void moveProbeManyObstacles() {
        var request = new ProbeMoveRequest(
                "FFFF",
                Direction.SOUTH,
                0,
                0,
                5,
                5,
                List.of(
                        new Point(0, 1),
                        new Point(0, 2),
                        new Point(0, 3),
                        new Point(0, 4)
                )
        );

        var response = probeService.moveProbe(request);

        assertEquals(0, response.finalRow());
        assertEquals(0, response.finalCol());
        assertTrue(response.stopped());

        assertEquals(1, response.visited().size());
        assertEquals(new Point(0, 0), response.visited().get(0));
    }

    @Test
    @DisplayName("Obstacle Hit, Move Probe")
    void moveProbeOneObstacleWithHit() {
        var request = new ProbeMoveRequest(
                "FFFF",
                Direction.SOUTH,
                0,
                0,
                5,
                5,
                List.of(
                        new Point(0, 2)
                )
        );

        var response = probeService.moveProbe(request);

        assertEquals(1, response.finalRow());
        assertEquals(0, response.finalCol());
        assertTrue(response.stopped());

        assertEquals(2, response.visited().size());
        assertEquals(new Point(0, 1), response.visited().get(1));
    }

    @Test
    @DisplayName("No Obstacle Hit, Move Probe")
    void moveProbeOneObstacleWithNoHit() {
        var request = new ProbeMoveRequest(
                "FFLFF",
                Direction.SOUTH,
                0,
                0,
                5,
                5,
                List.of(
                        new Point(4, 4)
                )
        );

        var response = probeService.moveProbe(request);

        assertEquals(2, response.finalRow());
        assertEquals(2, response.finalCol());
        assertEquals(Direction.EAST, response.direction());
        assertFalse(response.stopped());

        assertEquals(5, response.visited().size());
        assertEquals(new Point(2, 2), response.visited().get(4));
    }

    @Test
    @DisplayName("Starting at an obstacle, Move Probe")
    void moveProbeWithStartingAtObstacle() {
        var request = new ProbeMoveRequest(
                "FF",
                Direction.SOUTH,
                0,
                0,
                3,
                3,
                List.of(
                        new Point(0, 0)
                )
        );

        var response = probeService.moveProbe(request);
        assertEquals(0, response.finalRow());
        assertEquals(0, response.finalCol());
        assertEquals(Direction.SOUTH, response.direction());
        assertTrue(response.stopped());
        assertEquals(0, response.visited().size());
    }
}