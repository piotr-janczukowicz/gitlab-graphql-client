package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTodoCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenTargetIdIsNull() {
        final GitLabTodoCreateInputBuilder builder = GitLabTodoCreateInputBuilder.builder(
                        ModelCatalogFixtures.todoCreateInput())
                .targetId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("targetId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabTodoCreateInput input =
                GitLabTodoCreateInputBuilder.builder().targetId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("targetId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabTodoCreateInput input = GitLabTodoCreateInputBuilder.builder()
                .clientMutationId("x")
                .targetId("x")
                .noteId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("targetId", "x"), entry("noteId", "x"));
    }
}
