package com.datafinance.application.service;

import com.datafinance.application.exception.UnsupportedIssuerException;
import com.datafinance.application.port.in.RetrieveProductsUseCase;
import com.datafinance.application.port.out.RetrieveProductsFromIssuer;
import com.datafinance.application.port.out.models.RetrieveProductsResult;
import com.datafinance.domain.issuers.Issuers;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;

@ApplicationScoped
public class RetrieveProductsService implements RetrieveProductsUseCase {

  private final Map<Issuers, RetrieveProductsFromIssuer> ports = new EnumMap<>(Issuers.class);


  public RetrieveProductsService(Instance<RetrieveProductsFromIssuer> issuerPorts) {
    issuerPorts.forEach(port -> ports.put(port.issuer(), port));
  }

  @Override
  public RetrieveProductsResult retrieve(Issuers issuer) {
    return Optional.ofNullable(ports.get(issuer))
        .orElseThrow(() -> new UnsupportedIssuerException(issuer))
        .retrieveProducts();
  }
}
