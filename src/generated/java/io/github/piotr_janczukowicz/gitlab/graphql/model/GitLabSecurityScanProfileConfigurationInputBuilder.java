package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityScanProfileConfigurationInputBuilder {

    private GitLabSecurityScanProfileDependencyScanningConfigurationInput dependencyScanning;
    private GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInput dependencyScanningPostProcessing;
    private GitLabSecurityScanProfileSecretDetectionConfigurationInput secretDetection;
    private GitLabSecurityScanProfileSastConfigurationInput sast;
    private GitLabSecurityScanProfileTriageAndRemediationConfigurationInput triageAndRemediation;

    private GitLabSecurityScanProfileConfigurationInputBuilder() {}

    public static GitLabSecurityScanProfileConfigurationInputBuilder builder() {
        return new GitLabSecurityScanProfileConfigurationInputBuilder();
    }

    public static GitLabSecurityScanProfileConfigurationInputBuilder builder(final GitLabSecurityScanProfileConfigurationInput from) {
        return new GitLabSecurityScanProfileConfigurationInputBuilder()
                .dependencyScanning(from.dependencyScanning())
                .dependencyScanningPostProcessing(from.dependencyScanningPostProcessing())
                .secretDetection(from.secretDetection())
                .sast(from.sast())
                .triageAndRemediation(from.triageAndRemediation());
    }

    public GitLabSecurityScanProfileConfigurationInputBuilder dependencyScanning(final GitLabSecurityScanProfileDependencyScanningConfigurationInput dependencyScanning) {
        this.dependencyScanning = dependencyScanning;
        return this;
    }

    public GitLabSecurityScanProfileConfigurationInputBuilder dependencyScanningPostProcessing(final GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInput dependencyScanningPostProcessing) {
        this.dependencyScanningPostProcessing = dependencyScanningPostProcessing;
        return this;
    }

    public GitLabSecurityScanProfileConfigurationInputBuilder secretDetection(final GitLabSecurityScanProfileSecretDetectionConfigurationInput secretDetection) {
        this.secretDetection = secretDetection;
        return this;
    }

    public GitLabSecurityScanProfileConfigurationInputBuilder sast(final GitLabSecurityScanProfileSastConfigurationInput sast) {
        this.sast = sast;
        return this;
    }

    public GitLabSecurityScanProfileConfigurationInputBuilder triageAndRemediation(final GitLabSecurityScanProfileTriageAndRemediationConfigurationInput triageAndRemediation) {
        this.triageAndRemediation = triageAndRemediation;
        return this;
    }

    public GitLabSecurityScanProfileConfigurationInput build() {
        return new GitLabSecurityScanProfileConfigurationInput(dependencyScanning, dependencyScanningPostProcessing, secretDetection, sast, triageAndRemediation);
    }
}
