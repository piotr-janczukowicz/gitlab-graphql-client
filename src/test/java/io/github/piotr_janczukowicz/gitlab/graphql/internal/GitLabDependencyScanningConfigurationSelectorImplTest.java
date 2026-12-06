package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileDependencyResolutionJob;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileSecureLogLevel;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDependencyScanningConfigurationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"additionalCaCertBundle\":\"x\"" + ","
            + "\"analyzerImageVersion\":\"x\"" + "," + "\"apiScanDownloadDelay\":1" + "," + "\"apiTimeout\":1" + ","
            + "\"disabledResolutionJobs\":[\"MAVEN\"]" + "," + "\"enableManifestFallback\":true" + ","
            + "\"enableVulnerabilityScan\":true" + "," + "\"excludedPaths\":[\"x\"]" + "," + "\"gradleCliOpts\":\"x\""
            + "," + "\"gradleResolutionImage\":\"x\"" + "," + "\"includeDevDependencies\":true" + ","
            + "\"mavenArgs\":\"x\"" + "," + "\"mavenDependencyPluginVersion\":\"x\"" + ","
            + "\"mavenResolutionImage\":\"x\"" + "," + "\"maxDepth\":1" + "," + "\"pipDependencyPath\":\"x\"" + ","
            + "\"pipExtraIndexUrl\":[\"x\"]" + "," + "\"pipIndexUrl\":\"x\"" + ","
            + "\"pipManifestFileNamePattern\":\"x\"" + "," + "\"pipcompileLockfileFileNamePattern\":\"x\"" + ","
            + "\"pythonResolutionImage\":\"x\"" + "," + "\"runnerTags\":[\"x\"]" + ","
            + "\"searchIgnoreHiddenDirs\":true" + "," + "\"secureAnalyzersPrefix\":\"x\"" + ","
            + "\"secureLogLevel\":\"FATAL\"" + "," + "\"staticReachabilityEnabled\":true" + "}";

    private static List<Object> readWithArguments(final GitLabDependencyScanningConfigurationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.additionalCaCertBundle());
        values.add(selector.analyzerImageVersion());
        values.add(selector.apiScanDownloadDelay());
        values.add(selector.apiTimeout());
        values.add(selector.disabledResolutionJobs());
        values.add(selector.enableManifestFallback());
        values.add(selector.enableVulnerabilityScan());
        values.add(selector.excludedPaths());
        values.add(selector.gradleCliOpts());
        values.add(selector.gradleResolutionImage());
        values.add(selector.includeDevDependencies());
        values.add(selector.mavenArgs());
        values.add(selector.mavenDependencyPluginVersion());
        values.add(selector.mavenResolutionImage());
        values.add(selector.maxDepth());
        values.add(selector.pipDependencyPath());
        values.add(selector.pipExtraIndexUrl());
        values.add(selector.pipIndexUrl());
        values.add(selector.pipManifestFileNamePattern());
        values.add(selector.pipcompileLockfileFileNamePattern());
        values.add(selector.pythonResolutionImage());
        values.add(selector.runnerTags());
        values.add(selector.searchIgnoreHiddenDirs());
        values.add(selector.secureAnalyzersPrefix());
        values.add(selector.secureLogLevel());
        values.add(selector.staticReachabilityEnabled());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencyScanningConfigurationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyScanningConfigurationSelectorImpl::new,
                GitLabDependencyScanningConfigurationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        1,
                        1,
                        List.of(GitLabSecurityScanProfileDependencyResolutionJob.MAVEN),
                        true,
                        true,
                        List.of("x"),
                        "x",
                        "x",
                        true,
                        "x",
                        "x",
                        "x",
                        1,
                        "x",
                        List.of("x"),
                        "x",
                        "x",
                        "x",
                        "x",
                        List.of("x"),
                        true,
                        "x",
                        GitLabSecurityScanProfileSecureLogLevel.FATAL,
                        true);
    }
}
