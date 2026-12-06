package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSecurityScanProfileSecretDetectionConfigurationInputBuilder {

    private String secureAnalyzersPrefix;
    private GitLabSecurityScanProfileImageSuffix imageSuffix;
    private Boolean historicScan;
    private String logOptions;
    private List<String> excludedPaths;
    private String rulesetGitReference;
    private List<String> runnerTags;

    private GitLabSecurityScanProfileSecretDetectionConfigurationInputBuilder() {}

    public static GitLabSecurityScanProfileSecretDetectionConfigurationInputBuilder builder() {
        return new GitLabSecurityScanProfileSecretDetectionConfigurationInputBuilder();
    }

    public static GitLabSecurityScanProfileSecretDetectionConfigurationInputBuilder builder(final GitLabSecurityScanProfileSecretDetectionConfigurationInput from) {
        return new GitLabSecurityScanProfileSecretDetectionConfigurationInputBuilder()
                .secureAnalyzersPrefix(from.secureAnalyzersPrefix())
                .imageSuffix(from.imageSuffix())
                .historicScan(from.historicScan())
                .logOptions(from.logOptions())
                .excludedPaths(from.excludedPaths())
                .rulesetGitReference(from.rulesetGitReference())
                .runnerTags(from.runnerTags());
    }

    public GitLabSecurityScanProfileSecretDetectionConfigurationInputBuilder secureAnalyzersPrefix(final String secureAnalyzersPrefix) {
        this.secureAnalyzersPrefix = secureAnalyzersPrefix;
        return this;
    }

    public GitLabSecurityScanProfileSecretDetectionConfigurationInputBuilder imageSuffix(final GitLabSecurityScanProfileImageSuffix imageSuffix) {
        this.imageSuffix = imageSuffix;
        return this;
    }

    public GitLabSecurityScanProfileSecretDetectionConfigurationInputBuilder historicScan(final Boolean historicScan) {
        this.historicScan = historicScan;
        return this;
    }

    public GitLabSecurityScanProfileSecretDetectionConfigurationInputBuilder logOptions(final String logOptions) {
        this.logOptions = logOptions;
        return this;
    }

    public GitLabSecurityScanProfileSecretDetectionConfigurationInputBuilder excludedPaths(final List<String> excludedPaths) {
        this.excludedPaths = excludedPaths;
        return this;
    }

    public GitLabSecurityScanProfileSecretDetectionConfigurationInputBuilder rulesetGitReference(final String rulesetGitReference) {
        this.rulesetGitReference = rulesetGitReference;
        return this;
    }

    public GitLabSecurityScanProfileSecretDetectionConfigurationInputBuilder runnerTags(final List<String> runnerTags) {
        this.runnerTags = runnerTags;
        return this;
    }

    public GitLabSecurityScanProfileSecretDetectionConfigurationInput build() {
        return new GitLabSecurityScanProfileSecretDetectionConfigurationInput(secureAnalyzersPrefix, imageSuffix, historicScan, logOptions, excludedPaths, rulesetGitReference, runnerTags);
    }
}
