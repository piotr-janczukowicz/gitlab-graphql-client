package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdateNamespacePackageSettingsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNamespacePathIsNull() {
        final GitLabUpdateNamespacePackageSettingsInputBuilder builder =
                GitLabUpdateNamespacePackageSettingsInputBuilder.builder(
                                ModelCatalogFixtures.updateNamespacePackageSettingsInput())
                        .namespacePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespacePath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateNamespacePackageSettingsInput input =
                GitLabUpdateNamespacePackageSettingsInputBuilder.builder()
                        .namespacePath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("namespacePath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateNamespacePackageSettingsInput input =
                GitLabUpdateNamespacePackageSettingsInputBuilder.builder()
                        .clientMutationId("x")
                        .namespacePath("x")
                        .mavenDuplicatesAllowed(true)
                        .mavenDuplicateExceptionRegex("x")
                        .genericDuplicatesAllowed(true)
                        .genericDuplicateExceptionRegex("x")
                        .nugetDuplicatesAllowed(true)
                        .nugetDuplicateExceptionRegex("x")
                        .rubygemsDuplicatesAllowed(true)
                        .rubygemsDuplicateExceptionRegex("x")
                        .terraformModuleDuplicatesAllowed(true)
                        .terraformModuleDuplicateExceptionRegex("x")
                        .mavenPackageRequestsForwarding(true)
                        .npmPackageRequestsForwarding(true)
                        .pypiPackageRequestsForwarding(true)
                        .rubygemsPackageRequestsForwarding(true)
                        .lockMavenPackageRequestsForwarding(true)
                        .lockNpmPackageRequestsForwarding(true)
                        .lockPypiPackageRequestsForwarding(true)
                        .lockRubygemsPackageRequestsForwarding(true)
                        .nugetSymbolServerEnabled(true)
                        .auditEventsEnabled(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("namespacePath", "x"),
                        entry("mavenDuplicatesAllowed", true),
                        entry("mavenDuplicateExceptionRegex", "x"),
                        entry("genericDuplicatesAllowed", true),
                        entry("genericDuplicateExceptionRegex", "x"),
                        entry("nugetDuplicatesAllowed", true),
                        entry("nugetDuplicateExceptionRegex", "x"),
                        entry("rubygemsDuplicatesAllowed", true),
                        entry("rubygemsDuplicateExceptionRegex", "x"),
                        entry("terraformModuleDuplicatesAllowed", true),
                        entry("terraformModuleDuplicateExceptionRegex", "x"),
                        entry("mavenPackageRequestsForwarding", true),
                        entry("npmPackageRequestsForwarding", true),
                        entry("pypiPackageRequestsForwarding", true),
                        entry("rubygemsPackageRequestsForwarding", true),
                        entry("lockMavenPackageRequestsForwarding", true),
                        entry("lockNpmPackageRequestsForwarding", true),
                        entry("lockPypiPackageRequestsForwarding", true),
                        entry("lockRubygemsPackageRequestsForwarding", true),
                        entry("nugetSymbolServerEnabled", true),
                        entry("auditEventsEnabled", true));
    }
}
