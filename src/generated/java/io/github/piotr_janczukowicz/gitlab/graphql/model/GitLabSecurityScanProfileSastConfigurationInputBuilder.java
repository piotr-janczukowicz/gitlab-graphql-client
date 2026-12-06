package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSecurityScanProfileSastConfigurationInputBuilder {

    private String secureAnalyzersPrefix;
    private GitLabSecurityScanProfileImageSuffix imageSuffix;
    private String analyzerImageTag;
    private List<String> excludedAnalyzers;
    private List<String> excludedPaths;
    private GitLabSecurityScanProfileAdvancedSastPartialScan advancedSastPartialScan;
    private Boolean gitlabAdvSastIncrScan;
    private List<String> runnerTags;

    private GitLabSecurityScanProfileSastConfigurationInputBuilder() {}

    public static GitLabSecurityScanProfileSastConfigurationInputBuilder builder() {
        return new GitLabSecurityScanProfileSastConfigurationInputBuilder();
    }

    public static GitLabSecurityScanProfileSastConfigurationInputBuilder builder(final GitLabSecurityScanProfileSastConfigurationInput from) {
        return new GitLabSecurityScanProfileSastConfigurationInputBuilder()
                .secureAnalyzersPrefix(from.secureAnalyzersPrefix())
                .imageSuffix(from.imageSuffix())
                .analyzerImageTag(from.analyzerImageTag())
                .excludedAnalyzers(from.excludedAnalyzers())
                .excludedPaths(from.excludedPaths())
                .advancedSastPartialScan(from.advancedSastPartialScan())
                .gitlabAdvSastIncrScan(from.gitlabAdvSastIncrScan())
                .runnerTags(from.runnerTags());
    }

    public GitLabSecurityScanProfileSastConfigurationInputBuilder secureAnalyzersPrefix(final String secureAnalyzersPrefix) {
        this.secureAnalyzersPrefix = secureAnalyzersPrefix;
        return this;
    }

    public GitLabSecurityScanProfileSastConfigurationInputBuilder imageSuffix(final GitLabSecurityScanProfileImageSuffix imageSuffix) {
        this.imageSuffix = imageSuffix;
        return this;
    }

    public GitLabSecurityScanProfileSastConfigurationInputBuilder analyzerImageTag(final String analyzerImageTag) {
        this.analyzerImageTag = analyzerImageTag;
        return this;
    }

    public GitLabSecurityScanProfileSastConfigurationInputBuilder excludedAnalyzers(final List<String> excludedAnalyzers) {
        this.excludedAnalyzers = excludedAnalyzers;
        return this;
    }

    public GitLabSecurityScanProfileSastConfigurationInputBuilder excludedPaths(final List<String> excludedPaths) {
        this.excludedPaths = excludedPaths;
        return this;
    }

    public GitLabSecurityScanProfileSastConfigurationInputBuilder advancedSastPartialScan(final GitLabSecurityScanProfileAdvancedSastPartialScan advancedSastPartialScan) {
        this.advancedSastPartialScan = advancedSastPartialScan;
        return this;
    }

    public GitLabSecurityScanProfileSastConfigurationInputBuilder gitlabAdvSastIncrScan(final Boolean gitlabAdvSastIncrScan) {
        this.gitlabAdvSastIncrScan = gitlabAdvSastIncrScan;
        return this;
    }

    public GitLabSecurityScanProfileSastConfigurationInputBuilder runnerTags(final List<String> runnerTags) {
        this.runnerTags = runnerTags;
        return this;
    }

    public GitLabSecurityScanProfileSastConfigurationInput build() {
        return new GitLabSecurityScanProfileSastConfigurationInput(secureAnalyzersPrefix, imageSuffix, analyzerImageTag, excludedAnalyzers, excludedPaths, advancedSastPartialScan, gitlabAdvSastIncrScan, runnerTags);
    }
}
