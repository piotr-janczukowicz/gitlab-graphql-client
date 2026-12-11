package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralRoleRevocationInputTest {

    @Test
    void constructor_shouldRefuseNull_whenAssigneeIdIsNull() {
        final GitLabArtifactCentralRoleRevocationInputBuilder builder =
                GitLabArtifactCentralRoleRevocationInputBuilder.builder(
                                ModelCatalogFixtures.artifactCentralRoleRevocationInput())
                        .assigneeId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("assigneeId");
    }

    @Test
    void constructor_shouldRefuseNull_whenResourceIdIsNull() {
        final GitLabArtifactCentralRoleRevocationInputBuilder builder =
                GitLabArtifactCentralRoleRevocationInputBuilder.builder(
                                ModelCatalogFixtures.artifactCentralRoleRevocationInput())
                        .resourceId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("resourceId");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabArtifactCentralRoleRevocationInput input = GitLabArtifactCentralRoleRevocationInputBuilder.builder()
                .assigneeId("x")
                .resourceId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("assigneeId", "x"), entry("resourceId", "x"));
    }
}
