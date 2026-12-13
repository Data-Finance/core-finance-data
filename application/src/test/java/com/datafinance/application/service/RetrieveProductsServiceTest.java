package com.datafinance.application.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.datafinance.application.exception.UnsupportedIssuerException;
import com.datafinance.application.port.out.RetrieveProductsFromIssuer;
import com.datafinance.application.port.out.models.RetrieveProductsResult;
import com.datafinance.domain.issuers.Issuers;
import jakarta.enterprise.inject.Instance;
import java.util.List;
import org.junit.jupiter.api.Test;

class RetrieveProductsServiceTest {

  @SuppressWarnings("unchecked")
  private static Instance<RetrieveProductsFromIssuer> instanceOf(RetrieveProductsFromIssuer... ports) {
    Instance<RetrieveProductsFromIssuer> instance = mock(Instance.class);
    when(instance.iterator()).thenAnswer(inv -> List.of(ports).iterator());
    org.mockito.Mockito.doCallRealMethod().when(instance).forEach(org.mockito.ArgumentMatchers.any());
    return instance;
  }

  private static RetrieveProductsFromIssuer port(Issuers issuer, RetrieveProductsResult result) {
    RetrieveProductsFromIssuer port = mock(RetrieveProductsFromIssuer.class);
    when(port.issuer()).thenReturn(issuer);
    when(port.retrieveProducts()).thenReturn(result);
    return port;
  }

  @Test
  void delegatesToThePortOfTheRequestedIssuer() {
    var expected = new RetrieveProductsResult.Successfully(List.of());
    var service =
        new RetrieveProductsService(
            instanceOf(
                port(Issuers.EURIZON, expected),
                port(Issuers.UNICREDIT, new RetrieveProductsResult.NotFound())));

    assertEquals(expected, service.retrieve(Issuers.EURIZON));
  }

  @Test
  void throwsWhenNoPortHandlesTheIssuer() {
    var service =
        new RetrieveProductsService(
            instanceOf(port(Issuers.EURIZON, new RetrieveProductsResult.NotFound())));

    var exception =
        assertThrows(UnsupportedIssuerException.class, () -> service.retrieve(Issuers.UNICREDIT));

    assertEquals("UNSUPPORTED_ISSUER", exception.errorCode());
    assertEquals(501, exception.httpStatus());
  }
}
