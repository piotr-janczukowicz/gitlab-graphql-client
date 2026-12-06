package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCreateBoardInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateBoardInput input =
                GitLabCreateBoardInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateBoardInput input = GitLabCreateBoardInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .groupPath("x")
                .name("x")
                .hideBacklogList(true)
                .hideClosedList(true)
                .assigneeId("x")
                .milestoneId("x")
                .iterationId("x")
                .iterationCadenceId("x")
                .weight(1)
                .labels(List.of("x"))
                .labelIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("groupPath", "x"),
                        entry("name", "x"),
                        entry("hideBacklogList", true),
                        entry("hideClosedList", true),
                        entry("assigneeId", "x"),
                        entry("milestoneId", "x"),
                        entry("iterationId", "x"),
                        entry("iterationCadenceId", "x"),
                        entry("weight", 1),
                        entry("labels", List.of("x")),
                        entry("labelIds", List.of("x")));
    }
}
