package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSecurityScanProfileSastFalsePositiveInputBuilder {

    private GitLabVulnerabilitySeverity severityLevel;
    private List<String> cweClasses;
    private GitLabSecurityScanProfileRunMode runMode;

    private GitLabSecurityScanProfileSastFalsePositiveInputBuilder() {}

    public static GitLabSecurityScanProfileSastFalsePositiveInputBuilder builder() {
        return new GitLabSecurityScanProfileSastFalsePositiveInputBuilder();
    }

    public static GitLabSecurityScanProfileSastFalsePositiveInputBuilder builder(final GitLabSecurityScanProfileSastFalsePositiveInput from) {
        return new GitLabSecurityScanProfileSastFalsePositiveInputBuilder()
                .severityLevel(from.severityLevel())
                .cweClasses(from.cweClasses())
                .runMode(from.runMode());
    }

    public GitLabSecurityScanProfileSastFalsePositiveInputBuilder severityLevel(final GitLabVulnerabilitySeverity severityLevel) {
        this.severityLevel = severityLevel;
        return this;
    }

    public GitLabSecurityScanProfileSastFalsePositiveInputBuilder cweClasses(final List<String> cweClasses) {
        this.cweClasses = cweClasses;
        return this;
    }

    public GitLabSecurityScanProfileSastFalsePositiveInputBuilder runMode(final GitLabSecurityScanProfileRunMode runMode) {
        this.runMode = runMode;
        return this;
    }

    public GitLabSecurityScanProfileSastFalsePositiveInput build() {
        return new GitLabSecurityScanProfileSastFalsePositiveInput(severityLevel, cweClasses, runMode);
    }
}
