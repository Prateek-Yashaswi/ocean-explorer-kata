package py.natwest.assignment.model.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import py.natwest.assignment.model.dto.Point;
import py.natwest.assignment.model.enums.Direction;
import py.natwest.assignment.validations.probemoverequestvalidator.ValidProbeMoveRequest;

import java.util.List;

@ValidProbeMoveRequest
public record ProbeMoveRequest(

        @NotEmpty(message = "Please provide a suitable commands for the probe")
        String commands,

        @NotNull(message = "Probe must have a starting direction")
        Direction startingDirection,

        @PositiveOrZero
        @NotNull(message = "Probe must have a starting direction on X-axis")
        Integer startingColIdx,

        @PositiveOrZero
        @NotNull(message = "Probe must have a starting direction on Y-axis")
        Integer startingRowIdx,

        @Positive
        @NotNull(message = "Probe must move on a valid ocean floor. Floor width must be provided")
        Integer numCols,

        @Positive
        @NotNull(message = "Probe must move on a valid ocean floor. Floor height must be provided")
        Integer numRows,

        @Valid
        @NotNull(message = "Missing obstacles in your request, if you don't want obstacles, pass an empty list")
        List<Point> obstacles // This can be empty or null in case there are no obstacles on the ocean floor
) {
}
