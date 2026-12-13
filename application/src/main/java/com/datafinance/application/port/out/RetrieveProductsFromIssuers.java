package com.datafinance.application.port.out;

import com.datafinance.domain.issuers.Issuers;
import com.datafinance.application.port.out.models.RetrieveProductsResult;

public interface RetrieveProductsFromIssuers {

  RetrieveProductsResult retrieveProducts(Issuers issuer);
}
