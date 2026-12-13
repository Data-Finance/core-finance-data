package come.datafinance.domain.products;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import com.datafinance.domain.products.Isin;
import org.junit.jupiter.api.Test;

class IsinTest {

  private final String validIsin = "123456789012";
  private final String invalidIsin = "1233";

  @Test
  void should_create_isin_instance_if_isin_is_vaild() {
    // given when
    var isin = Isin.of(validIsin);

    // then
    assertThat(isin.code()).isNotEmpty();
    assertThat(isin.code()).isNotNull();
  }

  @Test
  void should_throw_IllegalArgumentException_when_length_is_not_12() {
    // then
    assertThatIllegalArgumentException()
        .isThrownBy(() -> Isin.of(invalidIsin))
        .withMessage("isin must have 12 chars");
  }
}
