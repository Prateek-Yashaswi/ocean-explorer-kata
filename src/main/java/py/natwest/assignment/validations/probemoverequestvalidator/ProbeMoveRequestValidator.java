package py.natwest.assignment.validations.probemoverequestvalidator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import py.natwest.assignment.model.request.ProbeMoveRequest;

public class ProbeMoveRequestValidator implements ConstraintValidator<ValidProbeMoveRequest, ProbeMoveRequest> {

    @Override
    public boolean isValid(ProbeMoveRequest request, ConstraintValidatorContext context) {

        context.disableDefaultConstraintViolation();

        if (request.startingRowIdx() > request.numRows() - 1) {
            addViolation(context, "startingRow", "startingRow must be within grid bounds");
            return false;
        }

        if (request.startingColIdx() > request.numCols() - 1) {
            addViolation(context, "startingCol", "startingCol must be within grid bounds");
            return false;
        }

        if (!request.commands().matches("[LRFB]+")) {
            addViolation(context, "commands", "Commands must only contain L, R, F, B");
            return false;
        }

        for (var obstacle : request.obstacles()) {
            if (obstacle.row() >= request.numRows() || obstacle.col() >= request.numCols()) {
                addViolation(context, "obstacles", "Obstacle out of bounds: (" + obstacle.row() + "," + obstacle.col() + ")");
                return false;
            }
        }

        return true;
    }

    private void addViolation(ConstraintValidatorContext context, String field, String message) {
        context.buildConstraintViolationWithTemplate(message)
                .addPropertyNode(field)
                .addConstraintViolation();
    }
}
