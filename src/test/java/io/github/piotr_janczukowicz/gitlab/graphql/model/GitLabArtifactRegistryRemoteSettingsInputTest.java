package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryRemoteSettingsInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabArtifactRegistryRemoteSettingsInput input =
                GitLabArtifactRegistryRemoteSettingsInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabArtifactRegistryRemoteSettingsInput input =
                GitLabArtifactRegistryRemoteSettingsInputBuilder.builder()
                        .url("x")
                        .cacheValidityHours(1)
                        .metadataCacheValidityHours(1)
                        .snapshotMetadataAlwaysRevalidate(true)
                        .credentials(OptionalNull.of(GitLabArtifactRegistryRemoteCredentialsInputBuilder.builder()
                                .build()))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("url", "x"),
                        entry("cacheValidityHours", 1),
                        entry("metadataCacheValidityHours", 1),
                        entry("snapshotMetadataAlwaysRevalidate", true),
                        entry("credentials", Map.ofEntries()));
    }

    @Test
    void toVariable_shouldSendNull_whenCredentialsIsExplicitlyNull() {
        final GitLabArtifactRegistryRemoteSettingsInput input =
                GitLabArtifactRegistryRemoteSettingsInputBuilder.builder()
                        .credentials(OptionalNull.ofNull())
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("credentials", null);
    }
}
