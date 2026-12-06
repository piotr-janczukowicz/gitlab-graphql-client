package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabSecurityScanProfileSastConfigurationInput(
        @Experimental @Nullable String secureAnalyzersPrefix,
        @Experimental @Nullable GitLabSecurityScanProfileImageSuffix imageSuffix,
        @Experimental @Nullable String analyzerImageTag,
        @Experimental @Nullable List<String> excludedAnalyzers,
        @Experimental @Nullable List<String> excludedPaths,
        @Experimental @Nullable GitLabSecurityScanProfileAdvancedSastPartialScan advancedSastPartialScan,
        @Experimental @Nullable Boolean gitlabAdvSastIncrScan,
        @Experimental @Nullable List<String> runnerTags) {
    public GitLabSecurityScanProfileSastConfigurationInput {
        excludedAnalyzers = ListUtils.copy(excludedAnalyzers);
        excludedPaths = ListUtils.copy(excludedPaths);
        runnerTags = ListUtils.copy(runnerTags);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("secureAnalyzersPrefix", secureAnalyzersPrefix)
                .value("imageSuffix", imageSuffix, GitLabSecurityScanProfileImageSuffix::value)
                .value("analyzerImageTag", analyzerImageTag)
                .value("excludedAnalyzers", excludedAnalyzers)
                .value("excludedPaths", excludedPaths)
                .value(
                        "advancedSastPartialScan",
                        advancedSastPartialScan,
                        GitLabSecurityScanProfileAdvancedSastPartialScan::value)
                .value("gitlabAdvSastIncrScan", gitlabAdvSastIncrScan)
                .value("runnerTags", runnerTags)
                .build();
    }
}
