package com.datafinance.domain.products;

import java.util.Objects;

public sealed interface Isin permits Isin.Impl {

  String code();

  static Isin of(String code) {
    return new Impl(code);
  }

  record Impl(String code) implements Isin {
    public Impl {
      Objects.requireNonNull(code, "code must not be null");
      if (code.length() != 12) {
        throw new IllegalArgumentException("isin must have 12 chars");
      }
    }
  }
}
