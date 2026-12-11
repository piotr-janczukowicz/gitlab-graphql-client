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
class GitLabArtifactRegistryRepositoryUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabArtifactRegistryRepositoryUpdateInputBuilder builder =
                GitLabArtifactRegistryRepositoryUpdateInputBuilder.builder(
                                ModelCatalogFixtures.artifactRegistryRepositoryUpdateInput())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabArtifactRegistryRepositoryUpdateInput input =
                GitLabArtifactRegistryRepositoryUpdateInputBuilder.builder()
                        .name("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabArtifactRegistryRepositoryUpdateInput input =
                GitLabArtifactRegistryRepositoryUpdateInputBuilder.builder()
                        .clientMutationId("x")
                        .settings(GitLabArtifactCentralRemoteSettingsInputBuilder.builder()
                                .build())
                        .upstreamRepositoryIds(List.of("x"))
                        .rpmSettings(GitLabArtifactCentralRpmSettingsInputBuilder.builder()
                                .build())
                        .debianSettings(GitLabArtifactCentralDebianSettingsInputBuilder.builder()
                                .build())
                        .name("x")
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
                        entry("visibility", "PRIVATE"),
                        entry("description", "x"));
    }
}
