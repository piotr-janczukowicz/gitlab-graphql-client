package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowScheduleLastRunSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiFlowScheduleTypeSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"active\":true" + "," + "\"consecutiveFailureCount\":1" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"cron\":\"x\"" + "," + "\"cronTimezone\":\"x\"" + ","
            + "\"description\":\"x\"" + "," + "\"flowTrigger\":{\"active\": true}" + "," + "\"id\":\"x\"" + ","
            + "\"lastRun\":{\"error\": \"x\"}" + "," + "\"nextRunAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiFlowScheduleTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.consecutiveFailureCount());
        values.add(selector.createdAt());
        values.add(selector.cron());
        values.add(selector.cronTimezone());
        values.add(selector.description());
        values.add(selector.flowTrigger(GitLabAiFlowTriggerTypeSelector::active));
        values.add(selector.id());
        values.add(selector.lastRun(GitLabAiFlowScheduleLastRunSelector::error));
        values.add(selector.nextRunAt());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiFlowScheduleTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiFlowScheduleTypeSelectorImpl::new,
                GitLabAiFlowScheduleTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        true,
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1.5,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }
}
