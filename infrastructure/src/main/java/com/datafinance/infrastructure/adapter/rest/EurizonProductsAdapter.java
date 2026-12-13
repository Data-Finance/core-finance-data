package com.datafinance.infrastructure.adapter.rest;

import com.datafinance.application.port.out.RetrieveProductsFromIssuer;
import com.datafinance.application.port.out.models.RetrieveProductsResult;
import com.datafinance.domain.issuers.Issuers;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
class EurizonProductsAdapter implements RetrieveProductsFromIssuer {

  @Override
  public Issuers issuer() {
    return Issuers.EURIZON;
  }

  @Override
  public RetrieveProductsResult retrieveProducts() {
    return new RetrieveProductsResult.NotFound();
  }
}
