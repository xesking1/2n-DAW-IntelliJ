package cat.paucasesnovescifp.unitat3.controller.api.error;

import cat.paucasesnovescifp.unitat3.service.exceptions.NotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(
            NotFoundException ex,
            WebRequest req){

        var body = new ApiError(
                Instant.now(),
                HttpStatus.NOT_FOUND.value(),
                "Not found",
                ex.getMessage(),
                req.getDescription(false),
                null
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(
            MethodArgumentNotValidException ex,
            WebRequest req){
        Map<String, String> fields = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(fe -> fields.put(fe.getField(), fe.getDefaultMessage()));
        var body = new ApiError(
                Instant.now(),
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                "Revisa els camps de la petició.",
                req.getDescription(false),
                fields);
        return ResponseEntity.badRequest().body(body);
        //return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneric(Exception ex,
                                                  WebRequest req){
        //Alternativa a fer 1 mètode per tipus d'excepció
        //És més elegant fer 1 excepció = 1 mètode
        if (ex instanceof HttpMessageNotReadableException){
            var body = new ApiError(
                    Instant.now(),
                    400,
                    "Bad Request",
                    "El cos de la petició ha de contenir un JSON vàlid amb els tipus esperats",
                    req.getDescription(false),
                    null);
            return ResponseEntity.badRequest().body(body);
        }

        if (ex instanceof ErrorResponse httpError){
            //400/405/415
            int status = httpError.getStatusCode().value();
            var body = new ApiError(
                    Instant.now(),
                    status,
                    HttpStatus.valueOf(status).getReasonPhrase(),
                    "La seva petició no ha pogut esser processada.",
                    req.getDescription(false),
                    null);
            return ResponseEntity.status(status).body(body);
        }

        //Sempre que és HTTP 500, feim log de l'stack trace
        log.error("Error inesperat en processar {}", req.getDescription(false), ex);
        var body = new ApiError(
                Instant.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal Server Error",
                "S'ha produït un error intern.",
                req.getDescription(false),
                null
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }

}
