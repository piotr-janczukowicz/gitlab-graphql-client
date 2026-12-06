package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityScanProfileDependencyScanningConfigurationInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityScanProfileDependencyScanningConfigurationInput input =
                GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder.builder()
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityScanProfileDependencyScanningConfigurationInput input =
                GitLabSecurityScanProfileDependencyScanningConfigurationInputBuilder.builder()
                        .secureAnalyzersPrefix("x")
                        .additionalCaCertBundle("x")
                        .secureLogLevel(GitLabSecurityScanProfileSecureLogLevel.FATAL)
                        .excludedPaths(List.of("x"))
                        .includeDevDependencies(true)
                        .maxDepth(1)
                        .pipDependencyPath("x")
                        .staticReachabilityEnabled(true)
                        .enableManifestFallback(true)
                        .pipcompileLockfileFileNamePattern("x")
                        .pipManifestFileNamePattern("x")
                        .enableVulnerabilityScan(true)
                        .apiTimeout(1)
                        .apiScanDownloadDelay(1)
                        .mavenDependencyPluginVersion("x")
                        .mavenArgs("x")
                        .gradleCliOpts("x")
                        .disabledResolutionJobs(List.of(GitLabSecurityScanProfileDependencyResolutionJob.MAVEN))
                        .mavenResolutionImage("x")
                        .gradleResolutionImage("x")
                        .pythonResolutionImage("x")
                        .pipIndexUrl("x")
                        .pipExtraIndexUrl(List.of("x"))
                        .searchIgnoreHiddenDirs(true)
                        .analyzerImageVersion("x")
                        .runnerTags(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("secureAnalyzersPrefix", "x"),
                        entry("additionalCaCertBundle", "x"),
                        entry("secureLogLevel", "FATAL"),
                        entry("excludedPaths", List.of("x")),
                        entry("includeDevDependencies", true),
                        entry("maxDepth", 1),
                        entry("pipDependencyPath", "x"),
                        entry("staticReachabilityEnabled", true),
                        entry("enableManifestFallback", true),
                        entry("pipcompileLockfileFileNamePattern", "x"),
                        entry("pipManifestFileNamePattern", "x"),
                        entry("enableVulnerabilityScan", true),
                        entry("apiTimeout", 1),
                        entry("apiScanDownloadDelay", 1),
                        entry("mavenDependencyPluginVersion", "x"),
                        entry("mavenArgs", "x"),
                        entry("gradleCliOpts", "x"),
                        entry("disabledResolutionJobs", List.of("MAVEN")),
                        entry("mavenResolutionImage", "x"),
                        entry("gradleResolutionImage", "x"),
                        entry("pythonResolutionImage", "x"),
                        entry("pipIndexUrl", "x"),
                        entry("pipExtraIndexUrl", List.of("x")),
                        entry("searchIgnoreHiddenDirs", true),
                        entry("analyzerImageVersion", "x"),
                        entry("runnerTags", List.of("x")));
    }
}
