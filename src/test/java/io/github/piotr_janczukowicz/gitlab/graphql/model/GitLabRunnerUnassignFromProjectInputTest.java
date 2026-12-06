package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRunnerUnassignFromProjectInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRunnerIdIsNull() {
        final GitLabRunnerUnassignFromProjectInputBuilder builder = GitLabRunnerUnassignFromProjectInputBuilder.builder(
                        ModelCatalogFixtures.runnerUnassignFromProjectInput())
                .runnerId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("runnerId");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabRunnerUnassignFromProjectInputBuilder builder = GitLabRunnerUnassignFromProjectInputBuilder.builder(
                        ModelCatalogFixtures.runnerUnassignFromProjectInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabRunnerUnassignFromProjectInput input = GitLabRunnerUnassignFromProjectInputBuilder.builder()
                .runnerId("x")
                .projectPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("runnerId", "x"), entry("projectPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabRunnerUnassignFromProjectInput input = GitLabRunnerUnassignFromProjectInputBuilder.builder()
                .clientMutationId("x")
                .runnerId("x")
                .projectPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("runnerId", "x"), entry("projectPath", "x"));
    }
}
