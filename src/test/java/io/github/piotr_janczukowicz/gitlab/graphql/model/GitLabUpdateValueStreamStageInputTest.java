package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdateValueStreamStageInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateValueStreamStageInput input =
                GitLabUpdateValueStreamStageInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateValueStreamStageInput input = GitLabUpdateValueStreamStageInputBuilder.builder()
                .name("x")
                .custom(true)
                .endEventIdentifier(GitLabValueStreamStageEvent.ISSUE_CREATED)
                .endEventLabelId("x")
                .hidden(true)
                .startEventIdentifier(GitLabValueStreamStageEvent.ISSUE_CREATED)
                .startEventLabelId("x")
                .id("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("name", "x"),
                        entry("custom", true),
                        entry("endEventIdentifier", "ISSUE_CREATED"),
                        entry("endEventLabelId", "x"),
                        entry("hidden", true),
                        entry("startEventIdentifier", "ISSUE_CREATED"),
                        entry("startEventLabelId", "x"),
                        entry("id", "x"));
    }
}
