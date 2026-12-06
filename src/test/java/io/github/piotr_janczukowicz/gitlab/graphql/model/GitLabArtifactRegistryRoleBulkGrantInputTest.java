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
class GitLabArtifactRegistryRoleBulkGrantInputTest {

    @Test
    void constructor_shouldRefuseNull_whenAssignmentsIsNull() {
        final GitLabArtifactRegistryRoleBulkGrantInputBuilder builder =
                GitLabArtifactRegistryRoleBulkGrantInputBuilder.builder(
                                ModelCatalogFixtures.artifactRegistryRoleBulkGrantInput())
                        .assignments(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("assignments");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabArtifactRegistryRoleBulkGrantInput input = GitLabArtifactRegistryRoleBulkGrantInputBuilder.builder()
                .assignments(List.of(GitLabArtifactRegistryRoleAssignmentInputBuilder.builder()
                        .assigneeId("x")
                        .resourceId("x")
                        .role(GitLabArtifactRegistryRole.ARTIFACT_VIEWER)
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry(
                        "assignments",
                        List.of(Map.ofEntries(
                                entry("assigneeId", "x"),
                                entry("resourceId", "x"),
                                entry("role", "ARTIFACT_VIEWER")))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabArtifactRegistryRoleBulkGrantInput input = GitLabArtifactRegistryRoleBulkGrantInputBuilder.builder()
                .clientMutationId("x")
                .assignments(List.of(GitLabArtifactRegistryRoleAssignmentInputBuilder.builder()
                        .assigneeId("x")
                        .resourceId("x")
                        .role(GitLabArtifactRegistryRole.ARTIFACT_VIEWER)
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry(
                                "assignments",
                                List.of(Map.ofEntries(
                                        entry("assigneeId", "x"),
                                        entry("resourceId", "x"),
                                        entry("role", "ARTIFACT_VIEWER")))));
    }
}
