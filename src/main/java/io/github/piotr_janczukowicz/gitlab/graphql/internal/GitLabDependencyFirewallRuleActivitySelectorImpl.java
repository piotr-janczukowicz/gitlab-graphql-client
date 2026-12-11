package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallPackageVersionEntrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallRuleActivitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallRuleLastModifiedSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallRuleType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyEnforcementType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyRelationType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDependencyFirewallRuleActivitySelectorImpl implements GitLabDependencyFirewallRuleActivitySelector {

    private final Cursor cursor;

    GitLabDependencyFirewallRuleActivitySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int activityCount() {
        return cursor.requiredScalar("activityCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> allowedPackageVersionEntries(
            final Function<GitLabDependencyFirewallPackageVersionEntrySelector, R> selection) {
        return cursor.list(
                "allowedPackageVersionEntries",
                child -> selection.apply(new GitLabDependencyFirewallPackageVersionEntrySelectorImpl(child)));
    }

    @Override
    public int blockedCount() {
        return cursor.requiredScalar("blockedCount", LeafType.INT);
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R lastModified(
            final Function<GitLabDependencyFirewallRuleLastModifiedSelector, R> selection) {
        return cursor.object(
                "lastModified",
                child -> selection.apply(new GitLabDependencyFirewallRuleLastModifiedSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabPolicyEnforcementType mode() {
        return cursor.scalar(
                "mode", LeafType.ofEnum(GitLabPolicyEnforcementType::of, GitLabPolicyEnforcementType.ENFORCE));
    }

    @Override
    public <R extends @Nullable Object> List<R> packageVersionEntries(
            final Function<GitLabDependencyFirewallPackageVersionEntrySelector, R> selection) {
        return cursor.list(
                "packageVersionEntries",
                child -> selection.apply(new GitLabDependencyFirewallPackageVersionEntrySelectorImpl(child)));
    }

    @Override
    public @Nullable String policyName() {
        return cursor.scalar("policyName", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabDependencyFirewallRuleType ruleType() {
        return cursor.scalar(
                "ruleType",
                LeafType.ofEnum(GitLabDependencyFirewallRuleType::of, GitLabDependencyFirewallRuleType.LICENSE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R scope(final Function<GitLabPolicyScopeSelector, R> selection) {
        return cursor.object("scope", child -> selection.apply(new GitLabPolicyScopeSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R source(
            final Function<GitLabSecurityPolicySourceSelector, R> selection) {
        return cursor.object("source", child -> selection.apply(new GitLabSecurityPolicySourceSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabSecurityPolicyRelationType sourceRelationship() {
        return cursor.scalar(
                "sourceRelationship",
                LeafType.ofEnum(GitLabSecurityPolicyRelationType::of, GitLabSecurityPolicyRelationType.DIRECT));
    }

    @Override
    public int warnedCount() {
        return cursor.requiredScalar("warnedCount", LeafType.INT);
    }
}
