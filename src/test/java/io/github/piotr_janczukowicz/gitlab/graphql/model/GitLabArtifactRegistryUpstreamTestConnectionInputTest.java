package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryUpstreamTestConnectionInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFormatIsNull() {
        final GitLabArtifactRegistryUpstreamTestConnectionInputBuilder builder =
                GitLabArtifactRegistryUpstreamTestConnectionInputBuilder.builder(
                                ModelCatalogFixtures.artifactRegistryUpstreamTestConnectionInput())
                        .format(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("format");
    }

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitLabArtifactRegistryUpstreamTestConnectionInputBuilder builder =
                GitLabArtifactRegistryUpstreamTestConnectionInputBuilder.builder(
                                ModelCatalogFixtures.artifactRegistryUpstreamTestConnectionInput())
                        .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabArtifactRegistryUpstreamTestConnectionInput input =
                GitLabArtifactRegistryUpstreamTestConnectionInputBuilder.builder()
                        .format(GitLabArtifactRegistryRepositoryFormat.DOCKER)
                        .url("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("format", "DOCKER"), entry("url", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabArtifactRegistryUpstreamTestConnectionInput input =
                GitLabArtifactRegistryUpstreamTestConnectionInputBuilder.builder()
                        .clientMutationId("x")
                        .format(GitLabArtifactRegistryRepositoryFormat.DOCKER)
                        .url("x")
                        .credentials(GitLabArtifactRegistryRemoteCredentialsInputBuilder.builder()
                                .build())
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("format", "DOCKER"),
                        entry("url", "x"),
                        entry("credentials", Map.ofEntries()));
    }
}
