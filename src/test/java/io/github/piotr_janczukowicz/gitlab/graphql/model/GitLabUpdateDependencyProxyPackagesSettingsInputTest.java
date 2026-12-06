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
class GitLabUpdateDependencyProxyPackagesSettingsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabUpdateDependencyProxyPackagesSettingsInputBuilder builder =
                GitLabUpdateDependencyProxyPackagesSettingsInputBuilder.builder(
                                ModelCatalogFixtures.updateDependencyProxyPackagesSettingsInput())
                        .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void toString_shouldMaskTheValue_whenMavenExternalRegistryPasswordIsACredential() {
        final GitLabUpdateDependencyProxyPackagesSettingsInput value =
                GitLabUpdateDependencyProxyPackagesSettingsInputBuilder.builder(
                                ModelCatalogFixtures.updateDependencyProxyPackagesSettingsInput())
                        .mavenExternalRegistryPassword("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("mavenExternalRegistryPassword=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.mavenExternalRegistryPassword()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateDependencyProxyPackagesSettingsInput input =
                GitLabUpdateDependencyProxyPackagesSettingsInputBuilder.builder()
                        .projectPath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateDependencyProxyPackagesSettingsInput input =
                GitLabUpdateDependencyProxyPackagesSettingsInputBuilder.builder()
                        .clientMutationId("x")
                        .projectPath("x")
                        .enabled(true)
                        .mavenExternalRegistryUrl("x")
                        .mavenExternalRegistryUsername("x")
                        .mavenExternalRegistryPassword("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("enabled", true),
                        entry("mavenExternalRegistryUrl", "x"),
                        entry("mavenExternalRegistryUsername", "x"),
                        entry("mavenExternalRegistryPassword", "x"));
    }
}
