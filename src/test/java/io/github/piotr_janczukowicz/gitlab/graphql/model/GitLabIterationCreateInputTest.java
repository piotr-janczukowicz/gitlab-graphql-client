package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabIterationCreateInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabIterationCreateInput input =
                GitLabIterationCreateInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabIterationCreateInput input = GitLabIterationCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .groupPath("x")
                .iterationsCadenceId("x")
                .title("x")
                .description("x")
                .startDate("x")
                .dueDate("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("groupPath", "x"),
                        entry("iterationsCadenceId", "x"),
                        entry("title", "x"),
                        entry("description", "x"),
                        entry("startDate", "x"),
                        entry("dueDate", "x"));
    }
}
