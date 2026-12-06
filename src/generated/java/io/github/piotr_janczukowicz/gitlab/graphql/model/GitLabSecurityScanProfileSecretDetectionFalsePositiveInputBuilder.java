package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityScanProfileSecretDetectionFalsePositiveInputBuilder {

    private GitLabVulnerabilitySeverity severityLevel;
    private GitLabSecurityScanProfileRunMode runMode;

    private GitLabSecurityScanProfileSecretDetectionFalsePositiveInputBuilder() {}

    public static GitLabSecurityScanProfileSecretDetectionFalsePositiveInputBuilder builder() {
        return new GitLabSecurityScanProfileSecretDetectionFalsePositiveInputBuilder();
    }

    public static GitLabSecurityScanProfileSecretDetectionFalsePositiveInputBuilder builder(final GitLabSecurityScanProfileSecretDetectionFalsePositiveInput from) {
        return new GitLabSecurityScanProfileSecretDetectionFalsePositiveInputBuilder()
                .severityLevel(from.severityLevel())
                .runMode(from.runMode());
    }

    public GitLabSecurityScanProfileSecretDetectionFalsePositiveInputBuilder severityLevel(final GitLabVulnerabilitySeverity severityLevel) {
        this.severityLevel = severityLevel;
        return this;
    }

    public GitLabSecurityScanProfileSecretDetectionFalsePositiveInputBuilder runMode(final GitLabSecurityScanProfileRunMode runMode) {
        this.runMode = runMode;
        return this;
    }

    public GitLabSecurityScanProfileSecretDetectionFalsePositiveInput build() {
        return new GitLabSecurityScanProfileSecretDetectionFalsePositiveInput(severityLevel, runMode);
    }
}
