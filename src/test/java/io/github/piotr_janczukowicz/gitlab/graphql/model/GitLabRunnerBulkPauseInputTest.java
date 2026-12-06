package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRunnerBulkPauseInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdsIsNull() {
        final GitLabRunnerBulkPauseInputBuilder builder = GitLabRunnerBulkPauseInputBuilder.builder(
                        ModelCatalogFixtures.runnerBulkPauseInput())
                .ids(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ids");
    }

    @Test
    void constructor_shouldRefuseNull_whenPausedIsNull() {
        final GitLabRunnerBulkPauseInputBuilder builder = GitLabRunnerBulkPauseInputBuilder.builder(
                        ModelCatalogFixtures.runnerBulkPauseInput())
                .paused(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("paused");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabRunnerBulkPauseInput input = GitLabRunnerBulkPauseInputBuilder.builder()
                .ids(List.of("x"))
                .paused(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("ids", List.of("x")), entry("paused", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabRunnerBulkPauseInput input = GitLabRunnerBulkPauseInputBuilder.builder()
                .clientMutationId("x")
                .ids(List.of("x"))
                .paused(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("ids", List.of("x")), entry("paused", true));
    }
}
