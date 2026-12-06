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
class GitLabAiFlowTriggerUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabAiFlowTriggerUpdateInputBuilder builder = GitLabAiFlowTriggerUpdateInputBuilder.builder(
                        ModelCatalogFixtures.aiFlowTriggerUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiFlowTriggerUpdateInput input =
                GitLabAiFlowTriggerUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiFlowTriggerUpdateInput input = GitLabAiFlowTriggerUpdateInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .userId("x")
                .description("x")
                .eventTypes(List.of(1))
                .configPath("x")
                .aiCatalogItemConsumerId("x")
                .filter(GitLabJson.of("text"))
                .goals(GitLabJson.of("text"))
                .statusOnFinish("x")
                .readyMergeRequestsOnFinish(true)
                .active(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("userId", "x"),
                        entry("description", "x"),
                        entry("eventTypes", List.of(1)),
                        entry("configPath", "x"),
                        entry("aiCatalogItemConsumerId", "x"),
                        entry("filter", GitLabJson.of("text")),
                        entry("goals", GitLabJson.of("text")),
                        entry("statusOnFinish", "x"),
                        entry("readyMergeRequestsOnFinish", true),
                        entry("active", true));
    }
}
