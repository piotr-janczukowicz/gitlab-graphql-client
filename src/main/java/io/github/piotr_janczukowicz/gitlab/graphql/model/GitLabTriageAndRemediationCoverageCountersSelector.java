package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabTriageAndRemediationCoverageCountersSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int autoCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int enabledCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int flowMissingCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int needsAttentionCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int notEnabledCount();
}
