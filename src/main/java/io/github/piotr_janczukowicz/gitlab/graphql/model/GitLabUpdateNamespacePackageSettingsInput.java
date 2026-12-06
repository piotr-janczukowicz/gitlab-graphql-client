package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUpdateNamespacePackageSettingsInput(
        @Nullable String clientMutationId,
        String namespacePath,
        @Nullable Boolean mavenDuplicatesAllowed,
        @Nullable String mavenDuplicateExceptionRegex,
        @Nullable Boolean genericDuplicatesAllowed,
        @Nullable String genericDuplicateExceptionRegex,
        @Nullable Boolean nugetDuplicatesAllowed,
        @Nullable String nugetDuplicateExceptionRegex,
        @Nullable Boolean rubygemsDuplicatesAllowed,
        @Nullable String rubygemsDuplicateExceptionRegex,
        @Nullable Boolean terraformModuleDuplicatesAllowed,
        @Nullable String terraformModuleDuplicateExceptionRegex,
        @Nullable Boolean mavenPackageRequestsForwarding,
        @Nullable Boolean npmPackageRequestsForwarding,
        @Nullable Boolean pypiPackageRequestsForwarding,
        @Nullable Boolean rubygemsPackageRequestsForwarding,
        @Nullable Boolean lockMavenPackageRequestsForwarding,
        @Nullable Boolean lockNpmPackageRequestsForwarding,
        @Nullable Boolean lockPypiPackageRequestsForwarding,
        @Nullable Boolean lockRubygemsPackageRequestsForwarding,
        @Nullable Boolean nugetSymbolServerEnabled,
        @Nullable Boolean auditEventsEnabled) {
    public GitLabUpdateNamespacePackageSettingsInput {
        requireNonNull(namespacePath, "namespacePath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespacePath", namespacePath)
                .value("mavenDuplicatesAllowed", mavenDuplicatesAllowed)
                .value("mavenDuplicateExceptionRegex", mavenDuplicateExceptionRegex)
                .value("genericDuplicatesAllowed", genericDuplicatesAllowed)
                .value("genericDuplicateExceptionRegex", genericDuplicateExceptionRegex)
                .value("nugetDuplicatesAllowed", nugetDuplicatesAllowed)
                .value("nugetDuplicateExceptionRegex", nugetDuplicateExceptionRegex)
                .value("rubygemsDuplicatesAllowed", rubygemsDuplicatesAllowed)
                .value("rubygemsDuplicateExceptionRegex", rubygemsDuplicateExceptionRegex)
                .value("terraformModuleDuplicatesAllowed", terraformModuleDuplicatesAllowed)
                .value("terraformModuleDuplicateExceptionRegex", terraformModuleDuplicateExceptionRegex)
                .value("mavenPackageRequestsForwarding", mavenPackageRequestsForwarding)
                .value("npmPackageRequestsForwarding", npmPackageRequestsForwarding)
                .value("pypiPackageRequestsForwarding", pypiPackageRequestsForwarding)
                .value("rubygemsPackageRequestsForwarding", rubygemsPackageRequestsForwarding)
                .value("lockMavenPackageRequestsForwarding", lockMavenPackageRequestsForwarding)
                .value("lockNpmPackageRequestsForwarding", lockNpmPackageRequestsForwarding)
                .value("lockPypiPackageRequestsForwarding", lockPypiPackageRequestsForwarding)
                .value("lockRubygemsPackageRequestsForwarding", lockRubygemsPackageRequestsForwarding)
                .value("nugetSymbolServerEnabled", nugetSymbolServerEnabled)
                .value("auditEventsEnabled", auditEventsEnabled)
                .build();
    }
}
