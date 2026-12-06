package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiFlowScheduleLastRunSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"error\":\"x\"" + "," + "\"ranAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"status\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiFlowScheduleLastRunSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.error());
        values.add(selector.ranAt());
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiFlowScheduleLastRunSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiFlowScheduleLastRunSelectorImpl::new,
                GitLabAiFlowScheduleLastRunSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", Instant.parse("2024-05-01T10:15:30Z"), "x");
    }
}
