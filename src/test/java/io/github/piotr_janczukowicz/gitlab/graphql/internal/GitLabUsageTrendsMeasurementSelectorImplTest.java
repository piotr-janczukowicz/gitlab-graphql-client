package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMeasurementIdentifier;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUsageTrendsMeasurementSelectorImplTest {

    private static final String RESPONSE = "{" + "\"count\":1" + "," + "\"identifier\":\"PROJECTS\"" + ","
            + "\"recordedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabUsageTrendsMeasurementSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count());
        values.add(selector.identifier());
        values.add(selector.recordedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUsageTrendsMeasurementSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUsageTrendsMeasurementSelectorImpl::new,
                GitLabUsageTrendsMeasurementSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(1, GitLabMeasurementIdentifier.PROJECTS, Instant.parse("2024-05-01T10:15:30Z"));
    }
}
