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
class GitLabArtifactRegistryRepositoryCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabArtifactRegistryRepositoryCreateInputBuilder builder =
                GitLabArtifactRegistryRepositoryCreateInputBuilder.builder(
                                ModelCatalogFixtures.artifactRegistryRepositoryCreateInput())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenFormatIsNull() {
        final GitLabArtifactRegistryRepositoryCreateInputBuilder builder =
                GitLabArtifactRegistryRepositoryCreateInputBuilder.builder(
                                ModelCatalogFixtures.artifactRegistryRepositoryCreateInput())
                        .format(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("format");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabArtifactRegistryRepositoryCreateInput input =
                GitLabArtifactRegistryRepositoryCreateInputBuilder.builder()
                        .name("x")
                        .format(GitLabArtifactCentralRepositoryFormat.DOCKER)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("format", "DOCKER"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabArtifactRegistryRepositoryCreateInput input =
                GitLabArtifactRegistryRepositoryCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .settings(GitLabArtifactCentralRemoteSettingsInputBuilder.builder()
                                .build())
                        .upstreamRepositoryIds(List.of("x"))
                        .rpmSettings(GitLabArtifactCentralRpmSettingsInputBuilder.builder()
                                .build())
                        .debianSettings(GitLabArtifactCentralDebianSettingsInputBuilder.builder()
                                .build())
                        .name("x")
                        .format(GitLabArtifactCentralRepositoryFormat.DOCKER)
                        .kind(GitLabArtifactCentralRepositoryKind.HOSTED)
                        .visibility(GitLabArtifactCentralRepositoryVisibility.PRIVATE)
                        .description("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("settings", Map.ofEntries()),
                        entry("upstreamRepositoryIds", List.of("x")),
                        entry("rpmSettings", Map.ofEntries()),
                        entry("debianSettings", Map.ofEntries()),
                        entry("name", "x"),
                        entry("format", "DOCKER"),
                        entry("kind", "HOSTED"),
                        entry("visibility", "PRIVATE"),
                        entry("description", "x"));
    }
}
