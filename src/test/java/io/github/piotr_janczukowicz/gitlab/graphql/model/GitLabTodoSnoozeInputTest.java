package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTodoSnoozeInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabTodoSnoozeInputBuilder builder = GitLabTodoSnoozeInputBuilder.builder(
                        ModelCatalogFixtures.todoSnoozeInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenSnoozeUntilIsNull() {
        final GitLabTodoSnoozeInputBuilder builder = GitLabTodoSnoozeInputBuilder.builder(
                        ModelCatalogFixtures.todoSnoozeInput())
                .snoozeUntil(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("snoozeUntil");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabTodoSnoozeInput input = GitLabTodoSnoozeInputBuilder.builder()
                .id("x")
                .snoozeUntil(Instant.parse("2024-05-01T10:15:30Z"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("snoozeUntil", "2024-05-01T10:15:30Z"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabTodoSnoozeInput input = GitLabTodoSnoozeInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .snoozeUntil(Instant.parse("2024-05-01T10:15:30Z"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("id", "x"), entry("snoozeUntil", "2024-05-01T10:15:30Z"));
    }
}
