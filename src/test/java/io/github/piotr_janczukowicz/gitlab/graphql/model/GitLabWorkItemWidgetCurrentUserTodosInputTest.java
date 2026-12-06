package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetCurrentUserTodosInputTest {

    @Test
    void constructor_shouldRefuseNull_whenActionIsNull() {
        final GitLabWorkItemWidgetCurrentUserTodosInputBuilder builder =
                GitLabWorkItemWidgetCurrentUserTodosInputBuilder.builder(
                                ModelCatalogFixtures.workItemWidgetCurrentUserTodosInput())
                        .action(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("action");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemWidgetCurrentUserTodosInput input =
                GitLabWorkItemWidgetCurrentUserTodosInputBuilder.builder()
                        .action(GitLabWorkItemTodoUpdateAction.MARK_AS_DONE)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("action", "MARK_AS_DONE"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemWidgetCurrentUserTodosInput input =
                GitLabWorkItemWidgetCurrentUserTodosInputBuilder.builder()
                        .action(GitLabWorkItemTodoUpdateAction.MARK_AS_DONE)
                        .todoId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("action", "MARK_AS_DONE"), entry("todoId", "x"));
    }
}
