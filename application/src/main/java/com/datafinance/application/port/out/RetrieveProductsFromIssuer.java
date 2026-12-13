package com.datafinance.application.port.out;

import com.datafinance.application.port.out.models.RetrieveProductsResult;
import com.datafinance.domain.issuers.Issuers;

public interface RetrieveProductsFromIssuer {

  Issuers issuer();

  RetrieveProductsResult retrieveProducts();
}
