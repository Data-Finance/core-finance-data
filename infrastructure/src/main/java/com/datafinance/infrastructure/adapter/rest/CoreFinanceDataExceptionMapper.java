package com.datafinance.infrastructure.adapter.rest;

import com.datafinance.domain.exception.CoreFinanceDataException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
class CoreFinanceDataExceptionMapper implements ExceptionMapper<CoreFinanceDataException> {

  @Override
  public Response toResponse(CoreFinanceDataException exception) {
    return Response.status(exception.httpStatus())
        .type(MediaType.APPLICATION_JSON)
        .entity(new ErrorResponse(exception.errorCode(), exception.getMessage()))
        .build();
  }
}
