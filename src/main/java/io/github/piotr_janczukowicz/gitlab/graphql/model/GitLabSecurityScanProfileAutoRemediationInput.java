package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabSecurityScanProfileAutoRemediationInput(
        @Experimental @Nullable Boolean enabled,
        @Experimental @Nullable Integer cooldown,
        @Experimental @Nullable GitLabVulnerabilitySeverity severityLevel,
        @Experimental @Nullable GitLabSecurityScanProfileUpgradePolicy upgradePolicy,
        @Experimental @Nullable Integer openMergeRequestsLimit,
        @Experimental @Nullable List<String> runnerTags,
        @Experimental @Nullable Boolean batchUpdates,
        @Experimental @Nullable Integer maxUpdatesPerBatch) {
    public GitLabSecurityScanProfileAutoRemediationInput {
        runnerTags = ListUtils.copy(runnerTags);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("enabled", enabled)
                .value("cooldown", cooldown)
                .value("severityLevel", severityLevel, GitLabVulnerabilitySeverity::value)
                .value("upgradePolicy", upgradePolicy, GitLabSecurityScanProfileUpgradePolicy::value)
                .value("openMergeRequestsLimit", openMergeRequestsLimit)
                .value("runnerTags", runnerTags)
                .value("batchUpdates", batchUpdates)
                .value("maxUpdatesPerBatch", maxUpdatesPerBatch)
                .build();
    }
}
