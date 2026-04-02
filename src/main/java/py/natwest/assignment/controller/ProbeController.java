package py.natwest.assignment.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import py.natwest.assignment.model.request.ProbeMoveRequest;
import py.natwest.assignment.model.response.MoveProbeResponse;
import py.natwest.assignment.service.interfaces.ProbeService;

@RestController
@Tag(name = "Probe Controller", description = "APIs for controlling probe movements")
@RequestMapping("/v1/probe")
public class ProbeController {

    private final ProbeService probeService;

    public ProbeController(ProbeService probeService) {
        this.probeService = probeService;
    }

    @PostMapping(value = "/move", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Probe moved successfully"),
            @ApiResponse(responseCode = "400", description = "Request validations failed"),
            @ApiResponse(responseCode = "500", description = "Something went wrong")
    })
    @Operation(description = "This will allow probe to move in any direction, returns a report with visited, stopped, grid, final position and final direction")
    public MoveProbeResponse moveProbe(@RequestBody @Valid ProbeMoveRequest moveRequest) {
        return probeService.moveProbe(moveRequest);
    }
}
