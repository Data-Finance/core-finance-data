package com.datafinance.domain.exception;

public abstract class CoreFinanceDataException extends RuntimeException {

  private final String errorCode;
  private final int httpStatus;

  protected CoreFinanceDataException(String errorCode, String message, int httpStatus) {
    super(message);
    this.errorCode = errorCode;
    this.httpStatus = httpStatus;
  }

  public String errorCode() {
    return errorCode;
  }

  public int httpStatus() {
    return httpStatus;
  }
}
