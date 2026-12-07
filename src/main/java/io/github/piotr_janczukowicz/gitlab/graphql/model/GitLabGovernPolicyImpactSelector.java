package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabGovernPolicyImpactSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean complete();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int compliantCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int projectsInScopeCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabGovernPolicyImpactUnavailableReason unavailableReason();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int violatingCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> violatingProjects(
            Function<GitLabGovernPolicyImpactProjectSelector, R> selection);
}
