package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAutoRemediationConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileUpgradePolicy;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabAutoRemediationConfigurationSelectorImpl implements GitLabAutoRemediationConfigurationSelector {

    private final Cursor cursor;

    GitLabAutoRemediationConfigurationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean batchUpdates() {
        return cursor.scalar("batchUpdates", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer cooldown() {
        return cursor.scalar("cooldown", LeafType.INT);
    }

    @Override
    public @Nullable Boolean enabled() {
        return cursor.scalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer maxUpdatesPerBatch() {
        return cursor.scalar("maxUpdatesPerBatch", LeafType.INT);
    }

    @Override
    public @Nullable Integer openMergeRequestsLimit() {
        return cursor.scalar("openMergeRequestsLimit", LeafType.INT);
    }

    @Override
    public List<String> runnerTags() {
        return cursor.scalarList("runnerTags", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabVulnerabilitySeverity severityLevel() {
        return cursor.scalar(
                "severityLevel", LeafType.ofEnum(GitLabVulnerabilitySeverity::of, GitLabVulnerabilitySeverity.INFO));
    }

    @Override
    public @Nullable GitLabSecurityScanProfileUpgradePolicy upgradePolicy() {
        return cursor.scalar(
                "upgradePolicy",
                LeafType.ofEnum(
                        GitLabSecurityScanProfileUpgradePolicy::of, GitLabSecurityScanProfileUpgradePolicy.PATCH));
    }
}
