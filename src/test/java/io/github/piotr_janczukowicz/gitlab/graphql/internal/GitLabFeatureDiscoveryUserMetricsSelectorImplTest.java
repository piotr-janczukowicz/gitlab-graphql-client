package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabFeatureDiscoveryUserMetricsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"lastDuoActivityOn\":\"2024-05-01\"" + ","
            + "\"resolveFeatureDiscoverySearchEventCount\":1" + "," + "\"totalEventCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabFeatureDiscoveryUserMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.lastDuoActivityOn());
        values.add(selector.resolveFeatureDiscoverySearchEventCount());
        values.add(selector.totalEventCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabFeatureDiscoveryUserMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabFeatureDiscoveryUserMetricsSelectorImpl::new,
                GitLabFeatureDiscoveryUserMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1), 1, 1);
    }
}
