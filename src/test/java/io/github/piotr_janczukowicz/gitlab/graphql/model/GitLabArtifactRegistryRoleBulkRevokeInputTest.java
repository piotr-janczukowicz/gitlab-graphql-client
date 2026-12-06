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
class GitLabArtifactRegistryRoleBulkRevokeInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRevocationsIsNull() {
        final GitLabArtifactRegistryRoleBulkRevokeInputBuilder builder =
                GitLabArtifactRegistryRoleBulkRevokeInputBuilder.builder(
                                ModelCatalogFixtures.artifactRegistryRoleBulkRevokeInput())
                        .revocations(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("revocations");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabArtifactRegistryRoleBulkRevokeInput input =
                GitLabArtifactRegistryRoleBulkRevokeInputBuilder.builder()
                        .revocations(List.of(GitLabArtifactRegistryRoleRevocationInputBuilder.builder()
                                .assigneeId("x")
                                .resourceId("x")
                                .build()))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry(
                        "revocations", List.of(Map.ofEntries(entry("assigneeId", "x"), entry("resourceId", "x")))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabArtifactRegistryRoleBulkRevokeInput input =
                GitLabArtifactRegistryRoleBulkRevokeInputBuilder.builder()
                        .clientMutationId("x")
                        .revocations(List.of(GitLabArtifactRegistryRoleRevocationInputBuilder.builder()
                                .assigneeId("x")
                                .resourceId("x")
                                .build()))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry(
                                "revocations",
                                List.of(Map.ofEntries(entry("assigneeId", "x"), entry("resourceId", "x")))));
    }
}
