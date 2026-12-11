package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallActivitySummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallEnforcementStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallSeverityCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDependencyFirewallActivitySummarySelectorImpl
        implements GitLabDependencyFirewallActivitySummarySelector {

    private final Cursor cursor;

    GitLabDependencyFirewallActivitySummarySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int activeRules() {
        return cursor.requiredScalar("activeRules", LeafType.INT);
    }

    @Override
    public int allowed() {
        return cursor.requiredScalar("allowed", LeafType.INT);
    }

    @Override
    public int blocked() {
        return cursor.requiredScalar("blocked", LeafType.INT);
    }

    @Override
    public int blockingRules() {
        return cursor.requiredScalar("blockingRules", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R enforcementStatus(
            final Function<GitLabDependencyFirewallEnforcementStatusSelector, R> selection) {
        return cursor.object(
                "enforcementStatus",
                child -> selection.apply(new GitLabDependencyFirewallEnforcementStatusSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer licenseRisksPrevented() {
        return cursor.scalar("licenseRisksPrevented", LeafType.INT);
    }

    @Override
    public @Nullable Integer licenseRisksWarnedOnly() {
        return cursor.scalar("licenseRisksWarnedOnly", LeafType.INT);
    }

    @Override
    public @Nullable Integer maliciousPackagesPrevented() {
        return cursor.scalar("maliciousPackagesPrevented", LeafType.INT);
    }

    @Override
    public @Nullable Integer maliciousPackagesWarnedOnly() {
        return cursor.scalar("maliciousPackagesWarnedOnly", LeafType.INT);
    }

    @Override
    public int totalTriggers() {
        return cursor.requiredScalar("totalTriggers", LeafType.INT);
    }

    @Override
    public @Nullable Integer vulnerabilitiesPrevented() {
        return cursor.scalar("vulnerabilitiesPrevented", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> vulnerabilitiesPreventedBySeverity(
            final Function<GitLabDependencyFirewallSeverityCountSelector, R> selection) {
        return cursor.list(
                "vulnerabilitiesPreventedBySeverity",
                child -> selection.apply(new GitLabDependencyFirewallSeverityCountSelectorImpl(child)));
    }

    @Override
    public int warned() {
        return cursor.requiredScalar("warned", LeafType.INT);
    }

    @Override
    public int warningRules() {
        return cursor.requiredScalar("warningRules", LeafType.INT);
    }
}
