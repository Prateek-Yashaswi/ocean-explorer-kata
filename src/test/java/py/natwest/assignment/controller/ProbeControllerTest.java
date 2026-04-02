package py.natwest.assignment.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import py.natwest.assignment.model.dto.Point;
import py.natwest.assignment.model.enums.Direction;
import py.natwest.assignment.model.request.ProbeMoveRequest;
import py.natwest.assignment.service.implementations.ProbeServiceImpl;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProbeController.class)
class ProbeControllerTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProbeServiceImpl probeService;

    @Test
    @DisplayName("Valid Request - Probe Controller")
    void validProbeRequest() throws Exception {

        var request = new ProbeMoveRequest(
                "FFBFRL",
                Direction.SOUTH,
                0,
                0,
                3,
                3,
                List.of()
        );

        mockMvc.perform(post("/v1/probe/move").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Invalid Starting Row, Out Of Bounds - Probe Controller")
    void invalidStartingRowInProbeRequest() throws Exception {

        var request = new ProbeMoveRequest(
                "FFBFRL",
                Direction.SOUTH,
                0,
                4,
                3,
                3,
                List.of()
        );

        mockMvc.perform(post("/v1/probe/move").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Invalid Starting Column, Out Of Bounds - Probe Controller")
    void invalidStartingColInProbeRequest() throws Exception {

        var request = new ProbeMoveRequest(
                "FFBFRL",
                Direction.SOUTH,
                4,
                0,
                3,
                3,
                List.of()
        );

        mockMvc.perform(post("/v1/probe/move").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Invalid numCols, Out Of Bounds - Probe Controller")
    void invalidNumberOfColumnsInProbeRequest() throws Exception {

        var request = new ProbeMoveRequest(
                "FFBFRL",
                Direction.SOUTH,
                0,
                0,
                -1,
                3,
                List.of()
        );

        mockMvc.perform(post("/v1/probe/move").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Invalid numRows, Out Of Bounds - Probe Controller")
    void invalidNumberOfRowsInProbeRequest() throws Exception {

        var request = new ProbeMoveRequest(
                "FFBFRL",
                Direction.SOUTH,
                0,
                0,
                1,
                -1,
                List.of()
        );

        mockMvc.perform(post("/v1/probe/move").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Invalid Obstacles, Out Of Bounds - Probe Controller")
    void invalidObstaclesInProbeRequest() throws Exception {

        var request = new ProbeMoveRequest(
                "FFBFRL",
                Direction.SOUTH,
                0,
                0,
                3,
                3,
                List.of(new Point(4, 4))
        );

        mockMvc.perform(post("/v1/probe/move").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Invalid commands, Only F B L R is allowed - Probe Controller")
    void invalidProbeCommands() throws Exception {

        var request = new ProbeMoveRequest(
                "FFBFRLT",
                Direction.SOUTH,
                0,
                0,
                3,
                3,
                List.of()
        );

        mockMvc.perform(post("/v1/probe/move").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

}