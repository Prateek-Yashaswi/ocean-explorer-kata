package py.natwest.assignment.model.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record Point(

        @PositiveOrZero
        @NotNull(message = "A point must have a value along X-axis")
        Integer col,

        @PositiveOrZero
        @NotNull(message = "A point must have a value along Y-axis")
        Integer row) {
}
