package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateNamespacePackageSettingsInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private Boolean mavenDuplicatesAllowed;
    private String mavenDuplicateExceptionRegex;
    private Boolean genericDuplicatesAllowed;
    private String genericDuplicateExceptionRegex;
    private Boolean nugetDuplicatesAllowed;
    private String nugetDuplicateExceptionRegex;
    private Boolean rubygemsDuplicatesAllowed;
    private String rubygemsDuplicateExceptionRegex;
    private Boolean terraformModuleDuplicatesAllowed;
    private String terraformModuleDuplicateExceptionRegex;
    private Boolean mavenPackageRequestsForwarding;
    private Boolean npmPackageRequestsForwarding;
    private Boolean pypiPackageRequestsForwarding;
    private Boolean rubygemsPackageRequestsForwarding;
    private Boolean lockMavenPackageRequestsForwarding;
    private Boolean lockNpmPackageRequestsForwarding;
    private Boolean lockPypiPackageRequestsForwarding;
    private Boolean lockRubygemsPackageRequestsForwarding;
    private Boolean nugetSymbolServerEnabled;
    private Boolean auditEventsEnabled;

    private GitLabUpdateNamespacePackageSettingsInputBuilder() {}

    public static GitLabUpdateNamespacePackageSettingsInputBuilder builder() {
        return new GitLabUpdateNamespacePackageSettingsInputBuilder();
    }

    public static GitLabUpdateNamespacePackageSettingsInputBuilder builder(final GitLabUpdateNamespacePackageSettingsInput from) {
        return new GitLabUpdateNamespacePackageSettingsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .mavenDuplicatesAllowed(from.mavenDuplicatesAllowed())
                .mavenDuplicateExceptionRegex(from.mavenDuplicateExceptionRegex())
                .genericDuplicatesAllowed(from.genericDuplicatesAllowed())
                .genericDuplicateExceptionRegex(from.genericDuplicateExceptionRegex())
                .nugetDuplicatesAllowed(from.nugetDuplicatesAllowed())
                .nugetDuplicateExceptionRegex(from.nugetDuplicateExceptionRegex())
                .rubygemsDuplicatesAllowed(from.rubygemsDuplicatesAllowed())
                .rubygemsDuplicateExceptionRegex(from.rubygemsDuplicateExceptionRegex())
                .terraformModuleDuplicatesAllowed(from.terraformModuleDuplicatesAllowed())
                .terraformModuleDuplicateExceptionRegex(from.terraformModuleDuplicateExceptionRegex())
                .mavenPackageRequestsForwarding(from.mavenPackageRequestsForwarding())
                .npmPackageRequestsForwarding(from.npmPackageRequestsForwarding())
                .pypiPackageRequestsForwarding(from.pypiPackageRequestsForwarding())
                .rubygemsPackageRequestsForwarding(from.rubygemsPackageRequestsForwarding())
                .lockMavenPackageRequestsForwarding(from.lockMavenPackageRequestsForwarding())
                .lockNpmPackageRequestsForwarding(from.lockNpmPackageRequestsForwarding())
                .lockPypiPackageRequestsForwarding(from.lockPypiPackageRequestsForwarding())
                .lockRubygemsPackageRequestsForwarding(from.lockRubygemsPackageRequestsForwarding())
                .nugetSymbolServerEnabled(from.nugetSymbolServerEnabled())
                .auditEventsEnabled(from.auditEventsEnabled());
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder mavenDuplicatesAllowed(final Boolean mavenDuplicatesAllowed) {
        this.mavenDuplicatesAllowed = mavenDuplicatesAllowed;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder mavenDuplicateExceptionRegex(final String mavenDuplicateExceptionRegex) {
        this.mavenDuplicateExceptionRegex = mavenDuplicateExceptionRegex;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder genericDuplicatesAllowed(final Boolean genericDuplicatesAllowed) {
        this.genericDuplicatesAllowed = genericDuplicatesAllowed;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder genericDuplicateExceptionRegex(final String genericDuplicateExceptionRegex) {
        this.genericDuplicateExceptionRegex = genericDuplicateExceptionRegex;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder nugetDuplicatesAllowed(final Boolean nugetDuplicatesAllowed) {
        this.nugetDuplicatesAllowed = nugetDuplicatesAllowed;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder nugetDuplicateExceptionRegex(final String nugetDuplicateExceptionRegex) {
        this.nugetDuplicateExceptionRegex = nugetDuplicateExceptionRegex;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder rubygemsDuplicatesAllowed(final Boolean rubygemsDuplicatesAllowed) {
        this.rubygemsDuplicatesAllowed = rubygemsDuplicatesAllowed;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder rubygemsDuplicateExceptionRegex(final String rubygemsDuplicateExceptionRegex) {
        this.rubygemsDuplicateExceptionRegex = rubygemsDuplicateExceptionRegex;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder terraformModuleDuplicatesAllowed(final Boolean terraformModuleDuplicatesAllowed) {
        this.terraformModuleDuplicatesAllowed = terraformModuleDuplicatesAllowed;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder terraformModuleDuplicateExceptionRegex(final String terraformModuleDuplicateExceptionRegex) {
        this.terraformModuleDuplicateExceptionRegex = terraformModuleDuplicateExceptionRegex;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder mavenPackageRequestsForwarding(final Boolean mavenPackageRequestsForwarding) {
        this.mavenPackageRequestsForwarding = mavenPackageRequestsForwarding;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder npmPackageRequestsForwarding(final Boolean npmPackageRequestsForwarding) {
        this.npmPackageRequestsForwarding = npmPackageRequestsForwarding;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder pypiPackageRequestsForwarding(final Boolean pypiPackageRequestsForwarding) {
        this.pypiPackageRequestsForwarding = pypiPackageRequestsForwarding;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder rubygemsPackageRequestsForwarding(final Boolean rubygemsPackageRequestsForwarding) {
        this.rubygemsPackageRequestsForwarding = rubygemsPackageRequestsForwarding;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder lockMavenPackageRequestsForwarding(final Boolean lockMavenPackageRequestsForwarding) {
        this.lockMavenPackageRequestsForwarding = lockMavenPackageRequestsForwarding;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder lockNpmPackageRequestsForwarding(final Boolean lockNpmPackageRequestsForwarding) {
        this.lockNpmPackageRequestsForwarding = lockNpmPackageRequestsForwarding;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder lockPypiPackageRequestsForwarding(final Boolean lockPypiPackageRequestsForwarding) {
        this.lockPypiPackageRequestsForwarding = lockPypiPackageRequestsForwarding;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder lockRubygemsPackageRequestsForwarding(final Boolean lockRubygemsPackageRequestsForwarding) {
        this.lockRubygemsPackageRequestsForwarding = lockRubygemsPackageRequestsForwarding;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder nugetSymbolServerEnabled(final Boolean nugetSymbolServerEnabled) {
        this.nugetSymbolServerEnabled = nugetSymbolServerEnabled;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInputBuilder auditEventsEnabled(final Boolean auditEventsEnabled) {
        this.auditEventsEnabled = auditEventsEnabled;
        return this;
    }

    public GitLabUpdateNamespacePackageSettingsInput build() {
        return new GitLabUpdateNamespacePackageSettingsInput(clientMutationId, namespacePath, mavenDuplicatesAllowed, mavenDuplicateExceptionRegex, genericDuplicatesAllowed, genericDuplicateExceptionRegex, nugetDuplicatesAllowed, nugetDuplicateExceptionRegex, rubygemsDuplicatesAllowed, rubygemsDuplicateExceptionRegex, terraformModuleDuplicatesAllowed, terraformModuleDuplicateExceptionRegex, mavenPackageRequestsForwarding, npmPackageRequestsForwarding, pypiPackageRequestsForwarding, rubygemsPackageRequestsForwarding, lockMavenPackageRequestsForwarding, lockNpmPackageRequestsForwarding, lockPypiPackageRequestsForwarding, lockRubygemsPackageRequestsForwarding, nugetSymbolServerEnabled, auditEventsEnabled);
    }
}
