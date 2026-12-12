package com.agroflow.irrigation.platform.u20241a860.shared.interfaces.rest;

import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.exceptions.InsufficientWaterVolumeException;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.exceptions.IrrigationDomainException;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.exceptions.WaterStationUnavailableException;
import com.agroflow.irrigation.platform.u20241a860.irrigation.domain.model.exceptions.WaterVolumeUnitMismatchException;
import com.agroflow.irrigation.platform.u20241a860.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u20241a860.shared.interfaces.rest.resources.MessageResource;
import com.agroflow.irrigation.platform.u20241a860.shared.interfaces.rest.transform.ResponseEntityAssembler;
import jakarta.validation.ConstraintViolationException;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(IrrigationDomainException.class)
    public ResponseEntity<MessageResource> handleDomainException(IrrigationDomainException exception) {
        ApplicationError error;
        if (exception instanceof WaterStationUnavailableException) {
            error = new ApplicationError("STATION_UNAVAILABLE", exception.getMessage());
        } else if (exception instanceof WaterVolumeUnitMismatchException) {
            error = new ApplicationError("UNIT_MISMATCH", exception.getMessage());
        } else if (exception instanceof InsufficientWaterVolumeException) {
            error = new ApplicationError("INSUFFICIENT_VOLUME", exception.getMessage());
        } else {
            error = ApplicationError.validationError("request", exception.getMessage());
        }
        return ResponseEntityAssembler.toErrorResponse(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<MessageResource> handleValidationException(
            MethodArgumentNotValidException exception) {
        String details = exception.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining("; "));
        return ResponseEntity.badRequest().body(new MessageResource(
                HttpStatus.BAD_REQUEST.value(),
                details.isBlank() ? "Invalid request" : details));
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<MessageResource> handleConstraintViolation(
            ConstraintViolationException exception) {
        String details = exception.getConstraintViolations().stream()
                .map(violation -> violation.getPropertyPath() + ": " + violation.getMessage())
                .collect(Collectors.joining("; "));
        return ResponseEntity.badRequest().body(new MessageResource(
                HttpStatus.BAD_REQUEST.value(),
                details.isBlank() ? "Invalid request" : details));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<MessageResource> handleUnreadableRequest() {
        return ResponseEntity.badRequest().body(
                new MessageResource(HttpStatus.BAD_REQUEST.value(), "Malformed request body"));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<MessageResource> handleUnexpectedException(Exception exception) {
        logger.error("Unexpected error while processing REST request", exception);
        return ResponseEntity.internalServerError().body(
                new MessageResource(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Unexpected internal error"));
    }
}
