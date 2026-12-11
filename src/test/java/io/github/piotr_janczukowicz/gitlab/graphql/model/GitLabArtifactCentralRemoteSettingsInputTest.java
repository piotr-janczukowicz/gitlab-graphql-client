package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralRemoteSettingsInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabArtifactCentralRemoteSettingsInput input =
                GitLabArtifactCentralRemoteSettingsInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabArtifactCentralRemoteSettingsInput input = GitLabArtifactCentralRemoteSettingsInputBuilder.builder()
                .url("x")
                .cacheValidityHours(1)
                .metadataCacheValidityHours(1)
                .snapshotMetadataAlwaysRevalidate(true)
                .credentials(OptionalNull.of(GitLabArtifactCentralRemoteCredentialsInputBuilder.builder()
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
        final GitLabArtifactCentralRemoteSettingsInput input = GitLabArtifactCentralRemoteSettingsInputBuilder.builder()
                .credentials(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("credentials", null);
    }
}
