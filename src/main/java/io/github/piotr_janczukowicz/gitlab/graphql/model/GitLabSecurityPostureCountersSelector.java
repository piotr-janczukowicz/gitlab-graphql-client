package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabSecurityPostureCountersSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int total();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int withFailures();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int withScanners();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int withStale();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer withTriageCoverage();
}
