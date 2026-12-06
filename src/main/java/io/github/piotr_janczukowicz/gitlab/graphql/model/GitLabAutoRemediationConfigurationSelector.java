package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAutoRemediationConfigurationSelector {

    @Nullable Boolean batchUpdates();

    @Nullable Integer cooldown();

    @Nullable Boolean enabled();

    @Nullable Integer maxUpdatesPerBatch();

    @Nullable Integer openMergeRequestsLimit();

    List<String> runnerTags();

    @Nullable GitLabVulnerabilitySeverity severityLevel();

    @Nullable GitLabSecurityScanProfileUpgradePolicy upgradePolicy();
}
