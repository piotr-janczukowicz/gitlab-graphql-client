package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetDescriptionInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemWidgetDescriptionInput input =
                GitLabWorkItemWidgetDescriptionInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemWidgetDescriptionInput input = GitLabWorkItemWidgetDescriptionInputBuilder.builder()
                .description("x")
                .taskListToggle(GitLabTaskListToggleInputBuilder.builder()
                        .checked(true)
                        .lineSource("x")
                        .lineSourcepos("x")
                        .build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("description", "x"),
                        entry(
                                "taskListToggle",
                                Map.ofEntries(
                                        entry("checked", true),
                                        entry("lineSource", "x"),
                                        entry("lineSourcepos", "x"))));
    }
}
