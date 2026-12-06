package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEnvironmentUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabEnvironmentUpdateInputBuilder builder = GitLabEnvironmentUpdateInputBuilder.builder(
                        ModelCatalogFixtures.environmentUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabEnvironmentUpdateInput input =
                GitLabEnvironmentUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabEnvironmentUpdateInput input = GitLabEnvironmentUpdateInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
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
                        entry("id", "x"),
                        entry("description", "x"),
                        entry("externalUrl", "x"),
                        entry("tier", "PRODUCTION"),
                        entry("clusterAgentId", "x"),
                        entry("kubernetesNamespace", "x"),
                        entry("fluxResourcePath", "x"),
                        entry("autoStopSetting", "ALWAYS"));
    }
}
