package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabWorkspaceCreateInputTest {

    private static GitLabWorkspaceCreateInputBuilder valid() {
        return GitLabWorkspaceCreateInputBuilder.builder(ModelCatalogFixtures.workspaceCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("clusterAgentId", valid().clusterAgentId(null)),
                Arguments.of("desiredState", valid().desiredState(null)),
                Arguments.of("projectId", valid().projectId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabWorkspaceCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkspaceCreateInput input = GitLabWorkspaceCreateInputBuilder.builder()
                .clusterAgentId("x")
                .desiredState("x")
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clusterAgentId", "x"), entry("desiredState", "x"), entry("projectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkspaceCreateInput input = GitLabWorkspaceCreateInputBuilder.builder()
                .clientMutationId("x")
                .clusterAgentId("x")
                .desiredState("x")
                .editor("x")
                .maxHoursBeforeTermination(1)
                .projectId("x")
                .devfileRef("x")
                .projectRef("x")
                .devfilePath("x")
                .variables(List.of(GitLabWorkspaceVariableInputBuilder.builder()
                        .key("x")
                        .value("x")
                        .build()))
                .workspaceVariables(List.of(GitLabWorkspaceVariableInputBuilder.builder()
                        .key("x")
                        .value("x")
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("clusterAgentId", "x"),
                        entry("desiredState", "x"),
                        entry("editor", "x"),
                        entry("maxHoursBeforeTermination", 1),
                        entry("projectId", "x"),
                        entry("devfileRef", "x"),
                        entry("projectRef", "x"),
                        entry("devfilePath", "x"),
                        entry("variables", List.of(Map.ofEntries(entry("key", "x"), entry("value", "x")))),
                        entry("workspaceVariables", List.of(Map.ofEntries(entry("key", "x"), entry("value", "x")))));
    }
}
