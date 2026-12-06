package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabPackageSettingsSelector {

    boolean auditEventsEnabled();

    @Nullable String genericDuplicateExceptionRegex();

    boolean genericDuplicatesAllowed();

    boolean lockMavenPackageRequestsForwarding();

    boolean lockNpmPackageRequestsForwarding();

    boolean lockPypiPackageRequestsForwarding();

    boolean lockRubygemsPackageRequestsForwarding();

    @Nullable String mavenDuplicateExceptionRegex();

    boolean mavenDuplicatesAllowed();

    @Nullable Boolean mavenPackageRequestsForwarding();

    boolean mavenPackageRequestsForwardingLocked();

    @Nullable Boolean npmPackageRequestsForwarding();

    boolean npmPackageRequestsForwardingLocked();

    @Nullable String nugetDuplicateExceptionRegex();

    boolean nugetDuplicatesAllowed();

    boolean nugetSymbolServerEnabled();

    @Nullable Boolean pypiPackageRequestsForwarding();

    boolean pypiPackageRequestsForwardingLocked();

    @Nullable String rubygemsDuplicateExceptionRegex();

    boolean rubygemsDuplicatesAllowed();

    @Nullable Boolean rubygemsPackageRequestsForwarding();

    boolean rubygemsPackageRequestsForwardingLocked();

    @Nullable String terraformModuleDuplicateExceptionRegex();

    boolean terraformModuleDuplicatesAllowed();
}
