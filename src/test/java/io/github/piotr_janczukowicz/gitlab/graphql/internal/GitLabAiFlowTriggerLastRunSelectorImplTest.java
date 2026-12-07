package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerRunStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiFlowTriggerLastRunSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"error\":\"x\"" + "," + "\"finishedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"fromSchedule\":true"
                    + "," + "\"startedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"status\":\"PENDING\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiFlowTriggerLastRunSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.error());
        values.add(selector.finishedAt());
        values.add(selector.fromSchedule());
        values.add(selector.startedAt());
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiFlowTriggerLastRunSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiFlowTriggerLastRunSelectorImpl::new,
                GitLabAiFlowTriggerLastRunSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabAiFlowTriggerRunStatus.PENDING);
    }
}
