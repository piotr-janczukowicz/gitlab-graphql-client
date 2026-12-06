package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityScanProfileTriageAndRemediationConfigurationInputBuilder {

    private GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInput sbomIngested;
    private GitLabSecurityScanProfileSastFalsePositiveInput sastFalsePositive;
    private GitLabSecurityScanProfileSastVulnerabilityResolutionInput sastVulnerabilityResolution;
    private GitLabSecurityScanProfileSecretDetectionFalsePositiveInput secretDetectionFalsePositive;
    private GitLabSecurityScanProfileVulnerabilityEnrichmentInput vulnerabilityEnrichment;

    private GitLabSecurityScanProfileTriageAndRemediationConfigurationInputBuilder() {}

    public static GitLabSecurityScanProfileTriageAndRemediationConfigurationInputBuilder builder() {
        return new GitLabSecurityScanProfileTriageAndRemediationConfigurationInputBuilder();
    }

    public static GitLabSecurityScanProfileTriageAndRemediationConfigurationInputBuilder builder(final GitLabSecurityScanProfileTriageAndRemediationConfigurationInput from) {
        return new GitLabSecurityScanProfileTriageAndRemediationConfigurationInputBuilder()
                .sbomIngested(from.sbomIngested())
                .sastFalsePositive(from.sastFalsePositive())
                .sastVulnerabilityResolution(from.sastVulnerabilityResolution())
                .secretDetectionFalsePositive(from.secretDetectionFalsePositive())
                .vulnerabilityEnrichment(from.vulnerabilityEnrichment());
    }

    public GitLabSecurityScanProfileTriageAndRemediationConfigurationInputBuilder sbomIngested(final GitLabSecurityScanProfileDependencyScanningPostProcessingConfigurationInput sbomIngested) {
        this.sbomIngested = sbomIngested;
        return this;
    }

    public GitLabSecurityScanProfileTriageAndRemediationConfigurationInputBuilder sastFalsePositive(final GitLabSecurityScanProfileSastFalsePositiveInput sastFalsePositive) {
        this.sastFalsePositive = sastFalsePositive;
        return this;
    }

    public GitLabSecurityScanProfileTriageAndRemediationConfigurationInputBuilder sastVulnerabilityResolution(final GitLabSecurityScanProfileSastVulnerabilityResolutionInput sastVulnerabilityResolution) {
        this.sastVulnerabilityResolution = sastVulnerabilityResolution;
        return this;
    }

    public GitLabSecurityScanProfileTriageAndRemediationConfigurationInputBuilder secretDetectionFalsePositive(final GitLabSecurityScanProfileSecretDetectionFalsePositiveInput secretDetectionFalsePositive) {
        this.secretDetectionFalsePositive = secretDetectionFalsePositive;
        return this;
    }

    public GitLabSecurityScanProfileTriageAndRemediationConfigurationInputBuilder vulnerabilityEnrichment(final GitLabSecurityScanProfileVulnerabilityEnrichmentInput vulnerabilityEnrichment) {
        this.vulnerabilityEnrichment = vulnerabilityEnrichment;
        return this;
    }

    public GitLabSecurityScanProfileTriageAndRemediationConfigurationInput build() {
        return new GitLabSecurityScanProfileTriageAndRemediationConfigurationInput(sbomIngested, sastFalsePositive, sastVulnerabilityResolution, secretDetectionFalsePositive, vulnerabilityEnrichment);
    }
}
