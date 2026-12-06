package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryRoleRevokeInputTest {

    @Test
    void constructor_shouldRefuseNull_whenAssigneeIdIsNull() {
        final GitLabArtifactRegistryRoleRevokeInputBuilder builder =
                GitLabArtifactRegistryRoleRevokeInputBuilder.builder(
                                ModelCatalogFixtures.artifactRegistryRoleRevokeInput())
                        .assigneeId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("assigneeId");
    }

    @Test
    void constructor_shouldRefuseNull_whenResourceIdIsNull() {
        final GitLabArtifactRegistryRoleRevokeInputBuilder builder =
                GitLabArtifactRegistryRoleRevokeInputBuilder.builder(
                                ModelCatalogFixtures.artifactRegistryRoleRevokeInput())
                        .resourceId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("resourceId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabArtifactRegistryRoleRevokeInput input = GitLabArtifactRegistryRoleRevokeInputBuilder.builder()
                .assigneeId("x")
                .resourceId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("assigneeId", "x"), entry("resourceId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabArtifactRegistryRoleRevokeInput input = GitLabArtifactRegistryRoleRevokeInputBuilder.builder()
                .clientMutationId("x")
                .assigneeId("x")
                .resourceId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("assigneeId", "x"), entry("resourceId", "x"));
    }
}
