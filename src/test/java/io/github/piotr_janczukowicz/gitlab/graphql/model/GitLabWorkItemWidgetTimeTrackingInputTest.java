package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetTimeTrackingInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemWidgetTimeTrackingInput input =
                GitLabWorkItemWidgetTimeTrackingInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemWidgetTimeTrackingInput input = GitLabWorkItemWidgetTimeTrackingInputBuilder.builder()
                .timeEstimate("x")
                .timelog(GitLabWorkItemWidgetTimeTrackingTimelogInputBuilder.builder()
                        .timeSpent("x")
                        .build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("timeEstimate", "x"), entry("timelog", Map.ofEntries(entry("timeSpent", "x"))));
    }
}
