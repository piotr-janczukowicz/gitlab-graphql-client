package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityScanProfileSastConfigurationInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityScanProfileSastConfigurationInput input =
                GitLabSecurityScanProfileSastConfigurationInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityScanProfileSastConfigurationInput input =
                GitLabSecurityScanProfileSastConfigurationInputBuilder.builder()
                        .secureAnalyzersPrefix("x")
                        .imageSuffix(GitLabSecurityScanProfileImageSuffix.DEFAULT)
                        .analyzerImageTag("x")
                        .excludedAnalyzers(List.of("x"))
                        .excludedPaths(List.of("x"))
                        .advancedSastPartialScan(GitLabSecurityScanProfileAdvancedSastPartialScan.DIFFERENTIAL)
                        .gitlabAdvSastIncrScan(true)
                        .runnerTags(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("secureAnalyzersPrefix", "x"),
                        entry("imageSuffix", "DEFAULT"),
                        entry("analyzerImageTag", "x"),
                        entry("excludedAnalyzers", List.of("x")),
                        entry("excludedPaths", List.of("x")),
                        entry("advancedSastPartialScan", "DIFFERENTIAL"),
                        entry("gitlabAdvSastIncrScan", true),
                        entry("runnerTags", List.of("x")));
    }
}
