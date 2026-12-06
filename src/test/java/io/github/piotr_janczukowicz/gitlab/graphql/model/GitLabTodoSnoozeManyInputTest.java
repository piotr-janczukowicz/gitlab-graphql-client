package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTodoSnoozeManyInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdsIsNull() {
        final GitLabTodoSnoozeManyInputBuilder builder = GitLabTodoSnoozeManyInputBuilder.builder(
                        ModelCatalogFixtures.todoSnoozeManyInput())
                .ids(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ids");
    }

    @Test
    void constructor_shouldRefuseNull_whenSnoozeUntilIsNull() {
        final GitLabTodoSnoozeManyInputBuilder builder = GitLabTodoSnoozeManyInputBuilder.builder(
                        ModelCatalogFixtures.todoSnoozeManyInput())
                .snoozeUntil(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("snoozeUntil");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabTodoSnoozeManyInput input = GitLabTodoSnoozeManyInputBuilder.builder()
                .ids(List.of("x"))
                .snoozeUntil(Instant.parse("2024-05-01T10:15:30Z"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("ids", List.of("x")), entry("snoozeUntil", "2024-05-01T10:15:30Z"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabTodoSnoozeManyInput input = GitLabTodoSnoozeManyInputBuilder.builder()
                .clientMutationId("x")
                .ids(List.of("x"))
                .snoozeUntil(Instant.parse("2024-05-01T10:15:30Z"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("ids", List.of("x")),
                        entry("snoozeUntil", "2024-05-01T10:15:30Z"));
    }
}
