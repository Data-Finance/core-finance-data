package com.datafinance.application.port.out.models;

import com.datafinance.domain.products.Product;
import java.util.List;

public sealed interface RetrieveProductsResult {

  record Successfully(List<Product> products) implements RetrieveProductsResult {}

  record NotFound() implements RetrieveProductsResult {}

  record Failure(String reason) implements RetrieveProductsResult {}
}
