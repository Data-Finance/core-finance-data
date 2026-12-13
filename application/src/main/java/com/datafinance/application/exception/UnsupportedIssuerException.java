package com.datafinance.application.exception;

import com.datafinance.domain.exception.CoreFinanceDataException;
import com.datafinance.domain.issuers.Issuers;

public class UnsupportedIssuerException extends CoreFinanceDataException {

  private static final String ERROR_CODE = "UNSUPPORTED_ISSUER";
  private static final int HTTP_STATUS_NOT_IMPLEMENTED = 501;

  public UnsupportedIssuerException(Issuers issuer) {
    super(ERROR_CODE, "Unsupported issuer: " + issuer, HTTP_STATUS_NOT_IMPLEMENTED);
  }
}
