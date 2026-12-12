package com.agroflow.irrigation.platform.u20241a860.shared.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u20241a860.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u20241a860.shared.application.result.Result;
import com.agroflow.irrigation.platform.u20241a860.shared.interfaces.rest.resources.MessageResource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.function.Function;

/** Maps application results to HTTP responses and localizes errors. */
public final class ResponseEntityAssembler {
    private ResponseEntityAssembler() {}
    public static <T,R> ResponseEntity<?> toResponseEntityFromResult(Result<T,ApplicationError> result,
            Function<T,R> assembler, HttpStatusCode status) {
        return switch (result) {
            case Result.Success<T,ApplicationError> success -> new ResponseEntity<>(assembler.apply(success.value()), status);
            case Result.Failure<T,ApplicationError> failure -> toErrorResponse(failure.error());
        };
    }
    public static ResponseEntity<MessageResource> toErrorResponse(ApplicationError error) {
        int status = switch (error.code()) {
            case "VALIDATION_ERROR" -> 400;
            case "STATION_NOT_FOUND" -> 404;
            case "STATION_CONFLICT", "STATION_UNAVAILABLE", "CONCURRENCY_CONFLICT" -> 409;
            case "UNIT_MISMATCH", "INSUFFICIENT_VOLUME" -> 422;
            default -> 500;
        };
        var key = "error." + error.code();
        var message = error.message();
        try {
            var bundle = ResourceBundle.getBundle("messages", LocaleContextHolder.getLocale());
            if (bundle.containsKey(key)) {
                message = bundle.getString(key);
            }
        } catch (MissingResourceException ignored) {
            // Use the application error message when no message bundle is configured.
        }
        return ResponseEntity.status(status).body(new MessageResource(status, message));
    }
}
