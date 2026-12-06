package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTodosMarkAllDoneInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabTodosMarkAllDoneInput input =
                GitLabTodosMarkAllDoneInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabTodosMarkAllDoneInput input = GitLabTodosMarkAllDoneInputBuilder.builder()
                .clientMutationId("x")
                .targetId("x")
                .authorId(List.of("x"))
                .projectId(List.of("x"))
                .groupId(List.of("x"))
                .action(List.of(GitLabTodoActionEnum.ASSIGNED))
                .type(List.of(GitLabTodoTargetEnum.COMMIT))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("targetId", "x"),
                        entry("authorId", List.of("x")),
                        entry("projectId", List.of("x")),
                        entry("groupId", List.of("x")),
                        entry("action", List.of("assigned")),
                        entry("type", List.of("COMMIT")));
    }
}
