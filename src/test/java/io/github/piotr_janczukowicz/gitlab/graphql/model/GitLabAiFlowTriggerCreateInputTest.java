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
class GitLabAiFlowTriggerCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabAiFlowTriggerCreateInputBuilder builder = GitLabAiFlowTriggerCreateInputBuilder.builder(
                        ModelCatalogFixtures.aiFlowTriggerCreateInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenDescriptionIsNull() {
        final GitLabAiFlowTriggerCreateInputBuilder builder = GitLabAiFlowTriggerCreateInputBuilder.builder(
                        ModelCatalogFixtures.aiFlowTriggerCreateInput())
                .description(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("description");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiFlowTriggerCreateInput input = GitLabAiFlowTriggerCreateInputBuilder.builder()
                .projectPath("x")
                .description("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("description", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiFlowTriggerCreateInput input = GitLabAiFlowTriggerCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .userId("x")
                .description("x")
                .eventTypes(List.of(1))
                .filter(GitLabJson.of("text"))
                .goals(GitLabJson.of("text"))
                .statusOnFinish("x")
                .readyMergeRequestsOnFinish(true)
                .configPath("x")
                .aiCatalogItemConsumerId("x")
                .active(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("userId", "x"),
                        entry("description", "x"),
                        entry("eventTypes", List.of(1)),
                        entry("filter", GitLabJson.of("text")),
                        entry("goals", GitLabJson.of("text")),
                        entry("statusOnFinish", "x"),
                        entry("readyMergeRequestsOnFinish", true),
                        entry("configPath", "x"),
                        entry("aiCatalogItemConsumerId", "x"),
                        entry("active", true));
    }
}
