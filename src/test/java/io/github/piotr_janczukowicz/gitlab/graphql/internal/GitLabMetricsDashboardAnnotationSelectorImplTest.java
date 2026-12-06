package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabMetricsDashboardAnnotationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"description\":\"x\"" + "," + "\"endingAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"id\":\"x\"" + "," + "\"panelId\":\"x\"" + "," + "\"startingAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabMetricsDashboardAnnotationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.endingAt());
        values.add(selector.id());
        values.add(selector.panelId());
        values.add(selector.startingAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMetricsDashboardAnnotationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMetricsDashboardAnnotationSelectorImpl::new,
                GitLabMetricsDashboardAnnotationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x", Instant.parse("2024-05-01T10:15:30Z"), "x", "x", Instant.parse("2024-05-01T10:15:30Z"));
    }
}
