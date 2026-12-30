package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabSecurityScanProfileSecretDetectionConfigurationInput(
        @Experimental @Nullable String secureAnalyzersPrefix,
        @Experimental @Nullable GitLabSecurityScanProfileImageSuffix imageSuffix,
        @Experimental @Nullable Boolean historicScan,
        @Experimental @Nullable String logOptions,
        @Experimental @Nullable List<String> excludedPaths,
        @Experimental @Nullable String rulesetGitReference,
        @Experimental @Nullable Boolean enableGss,
        @Experimental @Nullable Boolean gssEnableGenericSecrets,
        @Experimental @Nullable GitLabSecurityScanProfileGssMinConfidence gssMinConfidence,
        @Experimental @Nullable String gssAnalyzerVersion,
        @Experimental @Nullable List<String> runnerTags) {
    public GitLabSecurityScanProfileSecretDetectionConfigurationInput {
        excludedPaths = ListUtils.copy(excludedPaths);
        runnerTags = ListUtils.copy(runnerTags);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("secureAnalyzersPrefix", secureAnalyzersPrefix)
                .value("imageSuffix", imageSuffix, GitLabSecurityScanProfileImageSuffix::value)
                .value("historicScan", historicScan)
                .value("logOptions", logOptions)
                .value("excludedPaths", excludedPaths)
                .value("rulesetGitReference", rulesetGitReference)
                .value("enableGss", enableGss)
                .value("gssEnableGenericSecrets", gssEnableGenericSecrets)
                .value("gssMinConfidence", gssMinConfidence, GitLabSecurityScanProfileGssMinConfidence::value)
                .value("gssAnalyzerVersion", gssAnalyzerVersion)
                .value("runnerTags", runnerTags)
                .build();
    }
}
