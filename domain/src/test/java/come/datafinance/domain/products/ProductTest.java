package come.datafinance.domain.products;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.BDDAssertions.assertThat;

import com.datafinance.domain.issuers.Issuers;
import java.net.URI;
import java.util.Currency;
import java.util.Locale;

import com.datafinance.domain.products.Isin;
import com.datafinance.domain.products.Product;
import org.instancio.Instancio;
import org.junit.jupiter.api.Test;

class ProductTest {

  @Test
  void should_create_Product_instance() {
    // given
    final var isinCode = "123456789012";
    final var productName = "Eurizon Azioni";

    // when
    var product =
        new Product(
            Issuers.EURIZON,
            Isin.of(isinCode),
            productName,
            URI.create(
                "https://www.eurizoncapital.com/api/sitecore/ProductApi/DownloadProductDocument?documentId=732073"),
            Currency.getInstance(Locale.ITALY));

    assertThat(product).isNotNull();
    assertThat(product.isin().code()).isEqualTo(isinCode);
    assertThat(product.name()).isEqualTo(productName);
    assertThat(product.kidUri())
        .isEqualTo(
            URI.create(
                "https://www.eurizoncapital.com/api/sitecore/ProductApi/DownloadProductDocument?documentId=732073"));
  }

  @Test
  void should_not_create_Product_instance_for_invalid_isin() {
    // given
    final var isinCode = "12234";

    // when then
    assertThatIllegalArgumentException()
        .isThrownBy(() ->
            new Product(
                Issuers.EURIZON,
                Isin.of(isinCode),
                Instancio.create(String.class),
                Instancio.create(URI.class),
                Instancio.create(Currency.class)));
  }
}
