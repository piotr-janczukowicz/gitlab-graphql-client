package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPipelineExecutionProjectScheduleSelectorImplTest {

    private static final String RESPONSE = "{" + "\"cron\":\"x\"" + "," + "\"cronTimezone\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"nextRunAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"snoozedUntil\":\"2024-05-01T10:15:30Z\""
            + "," + "\"timeWindowSeconds\":1" + "}";

    private static List<Object> readWithArguments(final GitLabPipelineExecutionProjectScheduleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cron());
        values.add(selector.cronTimezone());
        values.add(selector.id());
        values.add(selector.nextRunAt());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.snoozedUntil());
        values.add(selector.timeWindowSeconds());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPipelineExecutionProjectScheduleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPipelineExecutionProjectScheduleSelectorImpl::new,
                GitLabPipelineExecutionProjectScheduleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1.5,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1);
    }
}
