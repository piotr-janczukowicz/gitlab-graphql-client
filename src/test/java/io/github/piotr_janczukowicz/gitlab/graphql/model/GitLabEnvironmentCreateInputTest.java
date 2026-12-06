package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEnvironmentCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabEnvironmentCreateInputBuilder builder = GitLabEnvironmentCreateInputBuilder.builder(
                        ModelCatalogFixtures.environmentCreateInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabEnvironmentCreateInputBuilder builder = GitLabEnvironmentCreateInputBuilder.builder(
                        ModelCatalogFixtures.environmentCreateInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabEnvironmentCreateInput input = GitLabEnvironmentCreateInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabEnvironmentCreateInput input = GitLabEnvironmentCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .name("x")
                .description("x")
                .externalUrl("x")
                .tier(GitLabDeploymentTier.PRODUCTION)
                .clusterAgentId("x")
                .kubernetesNamespace("x")
                .fluxResourcePath("x")
                .autoStopSetting(GitLabAutoStopSetting.ALWAYS)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("externalUrl", "x"),
                        entry("tier", "PRODUCTION"),
                        entry("clusterAgentId", "x"),
                        entry("kubernetesNamespace", "x"),
                        entry("fluxResourcePath", "x"),
                        entry("autoStopSetting", "ALWAYS"));
    }
}
