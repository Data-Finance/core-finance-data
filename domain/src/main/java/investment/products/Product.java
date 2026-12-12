package investment.products;

import issuers.Issuers;
import java.net.URI;
import java.util.Currency;

public record Product(Issuers issuers, Isin isin, String name, URI kidUri, Currency currency) {}
