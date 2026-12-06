package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScheduleTestRunState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPolicyScheduleTestRunSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE =
            "{" + "\"completed\":true" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"duration\":1" + ","
                    + "\"errorMessage\":\"x\"" + "," + "\"finishedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\""
                    + "," + "\"pipeline\":{\"active\": true}" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}"
                    + "," + "\"startedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"state\":\"PENDING\"" + "}";

    private static List<Object> readWithArguments(final GitLabPolicyScheduleTestRunSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.completed());
        values.add(selector.createdAt());
        values.add(selector.duration());
        values.add(selector.errorMessage());
        values.add(selector.finishedAt());
        values.add(selector.id());
        values.add(selector.pipeline(GitLabPipelineSelector::active));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.startedAt());
        values.add(selector.state());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPolicyScheduleTestRunSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPolicyScheduleTestRunSelectorImpl::new,
                GitLabPolicyScheduleTestRunSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        true,
                        1.5,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabPolicyScheduleTestRunState.PENDING);
    }
}
