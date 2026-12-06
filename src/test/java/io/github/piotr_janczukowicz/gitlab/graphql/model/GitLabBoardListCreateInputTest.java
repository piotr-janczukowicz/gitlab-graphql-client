package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBoardListCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenBoardIdIsNull() {
        final GitLabBoardListCreateInputBuilder builder = GitLabBoardListCreateInputBuilder.builder(
                        ModelCatalogFixtures.boardListCreateInput())
                .boardId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("boardId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabBoardListCreateInput input =
                GitLabBoardListCreateInputBuilder.builder().boardId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("boardId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabBoardListCreateInput input = GitLabBoardListCreateInputBuilder.builder()
                .clientMutationId("x")
                .backlog(true)
                .labelId("x")
                .boardId("x")
                .position(1)
                .milestoneId("x")
                .iterationId("x")
                .assigneeId("x")
                .statusId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("backlog", true),
                        entry("labelId", "x"),
                        entry("boardId", "x"),
                        entry("position", 1),
                        entry("milestoneId", "x"),
                        entry("iterationId", "x"),
                        entry("assigneeId", "x"),
                        entry("statusId", "x"));
    }
}
