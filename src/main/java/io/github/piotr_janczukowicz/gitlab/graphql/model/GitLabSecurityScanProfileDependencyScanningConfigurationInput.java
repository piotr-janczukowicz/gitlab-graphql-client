package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabSecurityScanProfileDependencyScanningConfigurationInput(
        @Experimental @Nullable String secureAnalyzersPrefix,
        @Experimental @Nullable String additionalCaCertBundle,
        @Experimental @Nullable GitLabSecurityScanProfileSecureLogLevel secureLogLevel,
        @Experimental @Nullable List<String> excludedPaths,
        @Experimental @Nullable Boolean includeDevDependencies,
        @Experimental @Nullable Integer maxDepth,
        @Experimental @Nullable String pipDependencyPath,
        @Experimental @Nullable Boolean staticReachabilityEnabled,
        @Experimental @Nullable Boolean enableManifestFallback,
        @Experimental @Nullable String pipcompileLockfileFileNamePattern,
        @Experimental @Nullable String pipManifestFileNamePattern,
        @Experimental @Nullable Boolean enableVulnerabilityScan,
        @Experimental @Nullable Integer apiTimeout,
        @Experimental @Nullable Integer apiScanDownloadDelay,
        @Experimental @Nullable String mavenDependencyPluginVersion,
        @Experimental @Nullable String mavenArgs,
        @Experimental @Nullable String gradleCliOpts,
        @Experimental @Nullable List<GitLabSecurityScanProfileDependencyResolutionJob> disabledResolutionJobs,
        @Experimental @Nullable String mavenResolutionImage,
        @Experimental @Nullable String gradleResolutionImage,
        @Experimental @Nullable String pythonResolutionImage,
        @Experimental @Nullable String pipIndexUrl,
        @Experimental @Nullable List<String> pipExtraIndexUrl,
        @Experimental @Nullable Boolean searchIgnoreHiddenDirs,
        @Experimental @Nullable String analyzerImageVersion,
        @Experimental @Nullable List<String> runnerTags) {
    public GitLabSecurityScanProfileDependencyScanningConfigurationInput {
        excludedPaths = ListUtils.copy(excludedPaths);
        disabledResolutionJobs = ListUtils.copy(disabledResolutionJobs);
        pipExtraIndexUrl = ListUtils.copy(pipExtraIndexUrl);
        runnerTags = ListUtils.copy(runnerTags);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("secureAnalyzersPrefix", secureAnalyzersPrefix)
                .value("additionalCaCertBundle", additionalCaCertBundle)
                .value("secureLogLevel", secureLogLevel, GitLabSecurityScanProfileSecureLogLevel::value)
                .value("excludedPaths", excludedPaths)
                .value("includeDevDependencies", includeDevDependencies)
                .value("maxDepth", maxDepth)
                .value("pipDependencyPath", pipDependencyPath)
                .value("staticReachabilityEnabled", staticReachabilityEnabled)
                .value("enableManifestFallback", enableManifestFallback)
                .value("pipcompileLockfileFileNamePattern", pipcompileLockfileFileNamePattern)
                .value("pipManifestFileNamePattern", pipManifestFileNamePattern)
                .value("enableVulnerabilityScan", enableVulnerabilityScan)
                .value("apiTimeout", apiTimeout)
                .value("apiScanDownloadDelay", apiScanDownloadDelay)
                .value("mavenDependencyPluginVersion", mavenDependencyPluginVersion)
                .value("mavenArgs", mavenArgs)
                .value("gradleCliOpts", gradleCliOpts)
                .values(
                        "disabledResolutionJobs",
                        disabledResolutionJobs,
                        GitLabSecurityScanProfileDependencyResolutionJob::value)
                .value("mavenResolutionImage", mavenResolutionImage)
                .value("gradleResolutionImage", gradleResolutionImage)
                .value("pythonResolutionImage", pythonResolutionImage)
                .value("pipIndexUrl", pipIndexUrl)
                .value("pipExtraIndexUrl", pipExtraIndexUrl)
                .value("searchIgnoreHiddenDirs", searchIgnoreHiddenDirs)
                .value("analyzerImageVersion", analyzerImageVersion)
                .value("runnerTags", runnerTags)
                .build();
    }
}
