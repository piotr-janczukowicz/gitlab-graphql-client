package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdateDependencyProxySettingsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupPathIsNull() {
        final GitLabUpdateDependencyProxySettingsInputBuilder builder =
                GitLabUpdateDependencyProxySettingsInputBuilder.builder(
                                ModelCatalogFixtures.updateDependencyProxySettingsInput())
                        .groupPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupPath");
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretIsACredential() {
        final GitLabUpdateDependencyProxySettingsInput value = GitLabUpdateDependencyProxySettingsInputBuilder.builder(
                        ModelCatalogFixtures.updateDependencyProxySettingsInput())
                .secret("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("secret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.secret()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateDependencyProxySettingsInput input = GitLabUpdateDependencyProxySettingsInputBuilder.builder()
                .groupPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("groupPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateDependencyProxySettingsInput input = GitLabUpdateDependencyProxySettingsInputBuilder.builder()
                .clientMutationId("x")
                .groupPath("x")
                .enabled(true)
                .identity("x")
                .secret("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("groupPath", "x"),
                        entry("enabled", true),
                        entry("identity", "x"),
                        entry("secret", "x"));
    }
}
