package com.datafinance.application.port.in;

import com.datafinance.application.port.out.models.RetrieveProductsResult;
import com.datafinance.domain.issuers.Issuers;

public interface RetrieveProductsUseCase {

  RetrieveProductsResult retrieve(Issuers issuer);
}
