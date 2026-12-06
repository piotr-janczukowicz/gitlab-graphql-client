package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInputBuilder {

    private GitLabSecurityScanProfileAutoRemediationInput autoRemediation;

    private GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInputBuilder() {}

    public static GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInputBuilder builder() {
        return new GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInputBuilder();
    }

    public static GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInputBuilder builder(final GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInput from) {
        return new GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInputBuilder()
                .autoRemediation(from.autoRemediation());
    }

    public GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInputBuilder autoRemediation(final GitLabSecurityScanProfileAutoRemediationInput autoRemediation) {
        this.autoRemediation = autoRemediation;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInput build() {
        return new GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInput(autoRemediation);
    }
}
