package py.natwest.assignment.service.interfaces;

import py.natwest.assignment.model.request.ProbeMoveRequest;
import py.natwest.assignment.model.response.MoveProbeResponse;

public interface ProbeService {

    MoveProbeResponse moveProbe(ProbeMoveRequest moveRequest);
}
