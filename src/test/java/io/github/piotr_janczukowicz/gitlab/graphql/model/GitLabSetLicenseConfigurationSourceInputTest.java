package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSetLicenseConfigurationSourceInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabSetLicenseConfigurationSourceInputBuilder builder =
                GitLabSetLicenseConfigurationSourceInputBuilder.builder(
                                ModelCatalogFixtures.setLicenseConfigurationSourceInput())
                        .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenSourceIsNull() {
        final GitLabSetLicenseConfigurationSourceInputBuilder builder =
                GitLabSetLicenseConfigurationSourceInputBuilder.builder(
                                ModelCatalogFixtures.setLicenseConfigurationSourceInput())
                        .source(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("source");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSetLicenseConfigurationSourceInput input = GitLabSetLicenseConfigurationSourceInputBuilder.builder()
                .projectPath("x")
                .source(GitLabSecurityPreferredLicenseSourceConfiguration.SBOM)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("source", "SBOM"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSetLicenseConfigurationSourceInput input = GitLabSetLicenseConfigurationSourceInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .source(GitLabSecurityPreferredLicenseSourceConfiguration.SBOM)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("projectPath", "x"), entry("source", "SBOM"));
    }
}
