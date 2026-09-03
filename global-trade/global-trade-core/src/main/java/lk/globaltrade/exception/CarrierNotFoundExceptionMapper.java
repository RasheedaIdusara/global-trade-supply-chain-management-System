package lk.globaltrade.exception;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;

public class CarrierNotFoundExceptionMapper implements ExceptionMapper<CarrierNotFoundException> {
    @Override
    public Response toResponse(CarrierNotFoundException e) {

        return Response
                .status(Response.Status.NOT_FOUND)
                .type(MediaType.APPLICATION_JSON)
                .entity(
                        new ErrorResponse(e.getMessage())
                )
                .build();

    }

    public static class ErrorResponse {

        private String message;

        public ErrorResponse() {
        }

        public ErrorResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}
