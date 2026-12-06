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
class GitLabPipelineTriggerCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabPipelineTriggerCreateInputBuilder builder = GitLabPipelineTriggerCreateInputBuilder.builder(
                        ModelCatalogFixtures.pipelineTriggerCreateInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenDescriptionIsNull() {
        final GitLabPipelineTriggerCreateInputBuilder builder = GitLabPipelineTriggerCreateInputBuilder.builder(
                        ModelCatalogFixtures.pipelineTriggerCreateInput())
                .description(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("description");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabPipelineTriggerCreateInput input = GitLabPipelineTriggerCreateInputBuilder.builder()
                .projectPath("x")
                .description("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("description", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabPipelineTriggerCreateInput input = GitLabPipelineTriggerCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .description("x")
                .expiresAt(Instant.parse("2024-05-01T10:15:30Z"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("description", "x"),
                        entry("expiresAt", "2024-05-01T10:15:30Z"));
    }
}
