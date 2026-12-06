package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSecurityScanProfileAutoRemediationInputBuilder {

    private Boolean enabled;
    private Integer cooldown;
    private GitLabVulnerabilitySeverity severityLevel;
    private GitLabSecurityScanProfileUpgradePolicy upgradePolicy;
    private Integer openMergeRequestsLimit;
    private List<String> runnerTags;
    private Boolean batchUpdates;
    private Integer maxUpdatesPerBatch;

    private GitLabSecurityScanProfileAutoRemediationInputBuilder() {}

    public static GitLabSecurityScanProfileAutoRemediationInputBuilder builder() {
        return new GitLabSecurityScanProfileAutoRemediationInputBuilder();
    }

    public static GitLabSecurityScanProfileAutoRemediationInputBuilder builder(final GitLabSecurityScanProfileAutoRemediationInput from) {
        return new GitLabSecurityScanProfileAutoRemediationInputBuilder()
                .enabled(from.enabled())
                .cooldown(from.cooldown())
                .severityLevel(from.severityLevel())
                .upgradePolicy(from.upgradePolicy())
                .openMergeRequestsLimit(from.openMergeRequestsLimit())
                .runnerTags(from.runnerTags())
                .batchUpdates(from.batchUpdates())
                .maxUpdatesPerBatch(from.maxUpdatesPerBatch());
    }

    public GitLabSecurityScanProfileAutoRemediationInputBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabSecurityScanProfileAutoRemediationInputBuilder cooldown(final Integer cooldown) {
        this.cooldown = cooldown;
        return this;
    }

    public GitLabSecurityScanProfileAutoRemediationInputBuilder severityLevel(final GitLabVulnerabilitySeverity severityLevel) {
        this.severityLevel = severityLevel;
        return this;
    }

    public GitLabSecurityScanProfileAutoRemediationInputBuilder upgradePolicy(final GitLabSecurityScanProfileUpgradePolicy upgradePolicy) {
        this.upgradePolicy = upgradePolicy;
        return this;
    }

    public GitLabSecurityScanProfileAutoRemediationInputBuilder openMergeRequestsLimit(final Integer openMergeRequestsLimit) {
        this.openMergeRequestsLimit = openMergeRequestsLimit;
        return this;
    }

    public GitLabSecurityScanProfileAutoRemediationInputBuilder runnerTags(final List<String> runnerTags) {
        this.runnerTags = runnerTags;
        return this;
    }

    public GitLabSecurityScanProfileAutoRemediationInputBuilder batchUpdates(final Boolean batchUpdates) {
        this.batchUpdates = batchUpdates;
        return this;
    }

    public GitLabSecurityScanProfileAutoRemediationInputBuilder maxUpdatesPerBatch(final Integer maxUpdatesPerBatch) {
        this.maxUpdatesPerBatch = maxUpdatesPerBatch;
        return this;
    }

    public GitLabSecurityScanProfileAutoRemediationInput build() {
        return new GitLabSecurityScanProfileAutoRemediationInput(enabled, cooldown, severityLevel, upgradePolicy, openMergeRequestsLimit, runnerTags, batchUpdates, maxUpdatesPerBatch);
    }
}
