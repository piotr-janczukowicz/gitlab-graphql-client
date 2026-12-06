package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEpicBoardListCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenBoardIdIsNull() {
        final GitLabEpicBoardListCreateInputBuilder builder = GitLabEpicBoardListCreateInputBuilder.builder(
                        ModelCatalogFixtures.epicBoardListCreateInput())
                .boardId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("boardId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabEpicBoardListCreateInput input =
                GitLabEpicBoardListCreateInputBuilder.builder().boardId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("boardId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabEpicBoardListCreateInput input = GitLabEpicBoardListCreateInputBuilder.builder()
                .clientMutationId("x")
                .backlog(true)
                .labelId("x")
                .boardId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("backlog", true),
                        entry("labelId", "x"),
                        entry("boardId", "x"));
    }
}
