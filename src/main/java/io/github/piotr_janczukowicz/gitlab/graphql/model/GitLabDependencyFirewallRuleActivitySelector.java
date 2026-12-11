package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDependencyFirewallRuleActivitySelector {

    int activityCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> allowedPackageVersionEntries(
            Function<GitLabDependencyFirewallPackageVersionEntrySelector, R> selection);

    int blockedCount();

    boolean enabled();

    String id();

    <R extends @Nullable Object> @Nullable R lastModified(
            Function<GitLabDependencyFirewallRuleLastModifiedSelector, R> selection);

    @Nullable GitLabPolicyEnforcementType mode();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> packageVersionEntries(
            Function<GitLabDependencyFirewallPackageVersionEntrySelector, R> selection);

    @Nullable String policyName();

    @Nullable GitLabDependencyFirewallRuleType ruleType();

    <R extends @Nullable Object> @Nullable R scope(Function<GitLabPolicyScopeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R source(Function<GitLabSecurityPolicySourceSelector, R> selection);

    @Nullable GitLabSecurityPolicyRelationType sourceRelationship();

    int warnedCount();
}
