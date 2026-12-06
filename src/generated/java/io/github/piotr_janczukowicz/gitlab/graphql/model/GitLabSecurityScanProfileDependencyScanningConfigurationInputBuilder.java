package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder {

    private String secureAnalyzersPrefix;
    private String additionalCaCertBundle;
    private GitLabSecurityScanProfileSecureLogLevel secureLogLevel;
    private List<String> excludedPaths;
    private Boolean includeDevDependencies;
    private Integer maxDepth;
    private String pipDependencyPath;
    private Boolean staticReachabilityEnabled;
    private Boolean enableManifestFallback;
    private String pipcompileLockfileFileNamePattern;
    private String pipManifestFileNamePattern;
    private Boolean enableVulnerabilityScan;
    private Integer apiTimeout;
    private Integer apiScanDownloadDelay;
    private String mavenDependencyPluginVersion;
    private String mavenArgs;
    private String gradleCliOpts;
    private List<GitLabSecurityScanProfileDependencyResolutionJob> disabledResolutionJobs;
    private String mavenResolutionImage;
    private String gradleResolutionImage;
    private String pythonResolutionImage;
    private String pipIndexUrl;
    private List<String> pipExtraIndexUrl;
    private Boolean searchIgnoreHiddenDirs;
    private String analyzerImageVersion;
    private List<String> runnerTags;

    private GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder() {}

    public static GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder builder() {
        return new GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder();
    }

    public static GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder builder(final GitLabSecurityScanProfileDependencyScanningConfigurationInput from) {
        return new GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder()
                .secureAnalyzersPrefix(from.secureAnalyzersPrefix())
                .additionalCaCertBundle(from.additionalCaCertBundle())
                .secureLogLevel(from.secureLogLevel())
                .excludedPaths(from.excludedPaths())
                .includeDevDependencies(from.includeDevDependencies())
                .maxDepth(from.maxDepth())
                .pipDependencyPath(from.pipDependencyPath())
                .staticReachabilityEnabled(from.staticReachabilityEnabled())
                .enableManifestFallback(from.enableManifestFallback())
                .pipcompileLockfileFileNamePattern(from.pipcompileLockfileFileNamePattern())
                .pipManifestFileNamePattern(from.pipManifestFileNamePattern())
                .enableVulnerabilityScan(from.enableVulnerabilityScan())
                .apiTimeout(from.apiTimeout())
                .apiScanDownloadDelay(from.apiScanDownloadDelay())
                .mavenDependencyPluginVersion(from.mavenDependencyPluginVersion())
                .mavenArgs(from.mavenArgs())
                .gradleCliOpts(from.gradleCliOpts())
                .disabledResolutionJobs(from.disabledResolutionJobs())
                .mavenResolutionImage(from.mavenResolutionImage())
                .gradleResolutionImage(from.gradleResolutionImage())
                .pythonResolutionImage(from.pythonResolutionImage())
                .pipIndexUrl(from.pipIndexUrl())
                .pipExtraIndexUrl(from.pipExtraIndexUrl())
                .searchIgnoreHiddenDirs(from.searchIgnoreHiddenDirs())
                .analyzerImageVersion(from.analyzerImageVersion())
                .runnerTags(from.runnerTags());
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder secureAnalyzersPrefix(final String secureAnalyzersPrefix) {
        this.secureAnalyzersPrefix = secureAnalyzersPrefix;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder additionalCaCertBundle(final String additionalCaCertBundle) {
        this.additionalCaCertBundle = additionalCaCertBundle;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder secureLogLevel(final GitLabSecurityScanProfileSecureLogLevel secureLogLevel) {
        this.secureLogLevel = secureLogLevel;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder excludedPaths(final List<String> excludedPaths) {
        this.excludedPaths = excludedPaths;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder includeDevDependencies(final Boolean includeDevDependencies) {
        this.includeDevDependencies = includeDevDependencies;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder maxDepth(final Integer maxDepth) {
        this.maxDepth = maxDepth;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder pipDependencyPath(final String pipDependencyPath) {
        this.pipDependencyPath = pipDependencyPath;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder staticReachabilityEnabled(final Boolean staticReachabilityEnabled) {
        this.staticReachabilityEnabled = staticReachabilityEnabled;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder enableManifestFallback(final Boolean enableManifestFallback) {
        this.enableManifestFallback = enableManifestFallback;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder pipcompileLockfileFileNamePattern(final String pipcompileLockfileFileNamePattern) {
        this.pipcompileLockfileFileNamePattern = pipcompileLockfileFileNamePattern;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder pipManifestFileNamePattern(final String pipManifestFileNamePattern) {
        this.pipManifestFileNamePattern = pipManifestFileNamePattern;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder enableVulnerabilityScan(final Boolean enableVulnerabilityScan) {
        this.enableVulnerabilityScan = enableVulnerabilityScan;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder apiTimeout(final Integer apiTimeout) {
        this.apiTimeout = apiTimeout;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder apiScanDownloadDelay(final Integer apiScanDownloadDelay) {
        this.apiScanDownloadDelay = apiScanDownloadDelay;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder mavenDependencyPluginVersion(final String mavenDependencyPluginVersion) {
        this.mavenDependencyPluginVersion = mavenDependencyPluginVersion;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder mavenArgs(final String mavenArgs) {
        this.mavenArgs = mavenArgs;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder gradleCliOpts(final String gradleCliOpts) {
        this.gradleCliOpts = gradleCliOpts;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder disabledResolutionJobs(final List<GitLabSecurityScanProfileDependencyResolutionJob> disabledResolutionJobs) {
        this.disabledResolutionJobs = disabledResolutionJobs;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder mavenResolutionImage(final String mavenResolutionImage) {
        this.mavenResolutionImage = mavenResolutionImage;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder gradleResolutionImage(final String gradleResolutionImage) {
        this.gradleResolutionImage = gradleResolutionImage;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder pythonResolutionImage(final String pythonResolutionImage) {
        this.pythonResolutionImage = pythonResolutionImage;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder pipIndexUrl(final String pipIndexUrl) {
        this.pipIndexUrl = pipIndexUrl;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder pipExtraIndexUrl(final List<String> pipExtraIndexUrl) {
        this.pipExtraIndexUrl = pipExtraIndexUrl;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder searchIgnoreHiddenDirs(final Boolean searchIgnoreHiddenDirs) {
        this.searchIgnoreHiddenDirs = searchIgnoreHiddenDirs;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder analyzerImageVersion(final String analyzerImageVersion) {
        this.analyzerImageVersion = analyzerImageVersion;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder runnerTags(final List<String> runnerTags) {
        this.runnerTags = runnerTags;
        return this;
    }

    public GitLabSecurityScanProfileDependencyScanningConfigurationInput build() {
        return new GitLabSecurityScanProfileDependencyScanningConfigurationInput(secureAnalyzersPrefix, additionalCaCertBundle, secureLogLevel, excludedPaths, includeDevDependencies, maxDepth, pipDependencyPath, staticReachabilityEnabled, enableManifestFallback, pipcompileLockfileFileNamePattern, pipManifestFileNamePattern, enableVulnerabilityScan, apiTimeout, apiScanDownloadDelay, mavenDependencyPluginVersion, mavenArgs, gradleCliOpts, disabledResolutionJobs, mavenResolutionImage, gradleResolutionImage, pythonResolutionImage, pipIndexUrl, pipExtraIndexUrl, searchIgnoreHiddenDirs, analyzerImageVersion, runnerTags);
    }
}
