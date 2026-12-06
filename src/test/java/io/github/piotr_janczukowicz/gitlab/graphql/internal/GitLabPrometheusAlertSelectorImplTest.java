package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPrometheusAlertSelectorImplTest {

    private static final String RESPONSE = "{" + "\"humanizedText\":\"x\"" + "," + "\"id\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabPrometheusAlertSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.humanizedText());
        values.add(selector.id());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPrometheusAlertSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPrometheusAlertSelectorImpl::new,
                GitLabPrometheusAlertSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
