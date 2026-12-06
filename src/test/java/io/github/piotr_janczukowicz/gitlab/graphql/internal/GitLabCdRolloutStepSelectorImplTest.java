package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutStepSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutStepState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdRolloutStepSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE =
            "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"environment\":{\"applicationsCount\": 1}" + ","
                    + "\"error\":\"x\"" + "," + "\"finishedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
                    + "\"name\":\"x\"" + "," + "\"params\":\"text\"" + "," + "\"parentPath\":\"x\"" + ","
                    + "\"path\":\"x\"" + "," + "\"startedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"state\":\"PENDING\""
                    + "," + "\"stepType\":\"x\"" + "," + "\"steps\":[{\"createdAt\": \"2024-05-01T10:15:30Z\"}]" + ","
                    + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabCdRolloutStepSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.environment(GitLabCdEnvironmentSelector::applicationsCount));
        values.add(selector.error());
        values.add(selector.finishedAt());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.params());
        values.add(selector.parentPath());
        values.add(selector.path());
        values.add(selector.startedAt());
        values.add(selector.state());
        values.add(selector.stepType());
        values.add(selector.steps(GitLabCdRolloutStepSelector::createdAt));
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCdRolloutStepSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCdRolloutStepSelectorImpl::new, GitLabCdRolloutStepSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        GitLabJson.of("text"),
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabCdRolloutStepState.PENDING,
                        "x",
                        List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }
}
