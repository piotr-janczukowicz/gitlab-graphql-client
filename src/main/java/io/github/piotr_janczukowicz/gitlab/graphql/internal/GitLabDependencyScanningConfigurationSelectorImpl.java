package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyScanningConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileDependencyResolutionJob;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileSecureLogLevel;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabDependencyScanningConfigurationSelectorImpl implements GitLabDependencyScanningConfigurationSelector {

    private final Cursor cursor;

    GitLabDependencyScanningConfigurationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String additionalCaCertBundle() {
        return cursor.scalar("additionalCaCertBundle", LeafType.STRING);
    }

    @Override
    public @Nullable String analyzerImageVersion() {
        return cursor.scalar("analyzerImageVersion", LeafType.STRING);
    }

    @Override
    public @Nullable Integer apiScanDownloadDelay() {
        return cursor.scalar("apiScanDownloadDelay", LeafType.INT);
    }

    @Override
    public @Nullable Integer apiTimeout() {
        return cursor.scalar("apiTimeout", LeafType.INT);
    }

    @Override
    public List<GitLabSecurityScanProfileDependencyResolutionJob> disabledResolutionJobs() {
        return cursor.scalarList(
                "disabledResolutionJobs",
                LeafType.ofEnum(
                        GitLabSecurityScanProfileDependencyResolutionJob::of,
                        GitLabSecurityScanProfileDependencyResolutionJob.MAVEN));
    }

    @Override
    public @Nullable Boolean enableManifestFallback() {
        return cursor.scalar("enableManifestFallback", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean enableVulnerabilityScan() {
        return cursor.scalar("enableVulnerabilityScan", LeafType.BOOLEAN);
    }

    @Override
    public List<String> excludedPaths() {
        return cursor.scalarList("excludedPaths", LeafType.STRING);
    }

    @Override
    public @Nullable String gradleCliOpts() {
        return cursor.scalar("gradleCliOpts", LeafType.STRING);
    }

    @Override
    public @Nullable String gradleResolutionImage() {
        return cursor.scalar("gradleResolutionImage", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean includeDevDependencies() {
        return cursor.scalar("includeDevDependencies", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String mavenArgs() {
        return cursor.scalar("mavenArgs", LeafType.STRING);
    }

    @Override
    public @Nullable String mavenDependencyPluginVersion() {
        return cursor.scalar("mavenDependencyPluginVersion", LeafType.STRING);
    }

    @Override
    public @Nullable String mavenResolutionImage() {
        return cursor.scalar("mavenResolutionImage", LeafType.STRING);
    }

    @Override
    public @Nullable Integer maxDepth() {
        return cursor.scalar("maxDepth", LeafType.INT);
    }

    @Override
    public @Nullable String pipDependencyPath() {
        return cursor.scalar("pipDependencyPath", LeafType.STRING);
    }

    @Override
    public List<String> pipExtraIndexUrl() {
        return cursor.scalarList("pipExtraIndexUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String pipIndexUrl() {
        return cursor.scalar("pipIndexUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String pipManifestFileNamePattern() {
        return cursor.scalar("pipManifestFileNamePattern", LeafType.STRING);
    }

    @Override
    public @Nullable String pipcompileLockfileFileNamePattern() {
        return cursor.scalar("pipcompileLockfileFileNamePattern", LeafType.STRING);
    }

    @Override
    public @Nullable String pythonResolutionImage() {
        return cursor.scalar("pythonResolutionImage", LeafType.STRING);
    }

    @Override
    public List<String> runnerTags() {
        return cursor.scalarList("runnerTags", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean searchIgnoreHiddenDirs() {
        return cursor.scalar("searchIgnoreHiddenDirs", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String secureAnalyzersPrefix() {
        return cursor.scalar("secureAnalyzersPrefix", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabSecurityScanProfileSecureLogLevel secureLogLevel() {
        return cursor.scalar(
                "secureLogLevel",
                LeafType.ofEnum(
                        GitLabSecurityScanProfileSecureLogLevel::of, GitLabSecurityScanProfileSecureLogLevel.FATAL));
    }

    @Override
    public @Nullable Boolean staticReachabilityEnabled() {
        return cursor.scalar("staticReachabilityEnabled", LeafType.BOOLEAN);
    }
}
