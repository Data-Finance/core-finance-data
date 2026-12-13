package com.datafinance.infrastructure.adapter.rest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import com.datafinance.application.exception.UnsupportedIssuerException;
import com.datafinance.domain.exception.CoreFinanceDataException;
import com.datafinance.domain.issuers.Issuers;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.Test;

class CoreFinanceDataExceptionMapperTest {

  private final CoreFinanceDataExceptionMapper mapper = new CoreFinanceDataExceptionMapper();

  @Test
  void mapsUnsupportedIssuerToNotImplemented() {
    Response response = mapper.toResponse(new UnsupportedIssuerException(Issuers.EURIZON));

    assertEquals(501, response.getStatus());
    assertEquals(MediaType.APPLICATION_JSON_TYPE, response.getMediaType());
    var body = assertInstanceOf(ErrorResponse.class, response.getEntity());
    assertEquals("UNSUPPORTED_ISSUER", body.code());
    assertEquals("Unsupported issuer: EURIZON", body.message());
  }

  @Test
  void usesStatusAndCodeCarriedByAnyCoreFinanceDataException() {
    var exception = new CoreFinanceDataException("SOME_CODE", "some message", 422) {};

    Response response = mapper.toResponse(exception);

    assertEquals(422, response.getStatus());
    var body = assertInstanceOf(ErrorResponse.class, response.getEntity());
    assertEquals("SOME_CODE", body.code());
    assertEquals("some message", body.message());
  }
}
