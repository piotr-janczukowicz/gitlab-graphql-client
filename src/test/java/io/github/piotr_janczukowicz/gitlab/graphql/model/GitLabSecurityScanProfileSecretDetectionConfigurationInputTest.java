package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityScanProfileSecretDetectionConfigurationInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityScanProfileSecretDetectionConfigurationInput input =
                GitLabSecurityScanProfileSecretDetectionConfigurationInputBuilder.builder()
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityScanProfileSecretDetectionConfigurationInput input =
                GitLabSecurityScanProfileSecretDetectionConfigurationInputBuilder.builder()
                        .secureAnalyzersPrefix("x")
                        .imageSuffix(GitLabSecurityScanProfileImageSuffix.DEFAULT)
                        .historicScan(true)
                        .logOptions("x")
                        .excludedPaths(List.of("x"))
                        .rulesetGitReference("x")
                        .enableGss(true)
                        .gssEnableGenericSecrets(true)
                        .gssMinConfidence(GitLabSecurityScanProfileGssMinConfidence.LOW)
                        .gssAnalyzerVersion("x")
                        .runnerTags(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("secureAnalyzersPrefix", "x"),
                        entry("imageSuffix", "DEFAULT"),
                        entry("historicScan", true),
                        entry("logOptions", "x"),
                        entry("excludedPaths", List.of("x")),
                        entry("rulesetGitReference", "x"),
                        entry("enableGss", true),
                        entry("gssEnableGenericSecrets", true),
                        entry("gssMinConfidence", "LOW"),
                        entry("gssAnalyzerVersion", "x"),
                        entry("runnerTags", List.of("x")));
    }
}
