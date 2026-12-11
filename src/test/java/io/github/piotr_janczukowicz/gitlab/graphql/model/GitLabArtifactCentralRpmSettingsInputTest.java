package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralRpmSettingsInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabArtifactCentralRpmSettingsInput input =
                GitLabArtifactCentralRpmSettingsInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabArtifactCentralRpmSettingsInput input = GitLabArtifactCentralRpmSettingsInputBuilder.builder()
                .signingKeyId("x")
                .secondarySigningKeyId(OptionalNull.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("signingKeyId", "x"), entry("secondarySigningKeyId", "x"));
    }

    @Test
    void toVariable_shouldSendNull_whenSecondarySigningKeyIdIsExplicitlyNull() {
        final GitLabArtifactCentralRpmSettingsInput input = GitLabArtifactCentralRpmSettingsInputBuilder.builder()
                .secondarySigningKeyId(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("secondarySigningKeyId", null);
    }
}
