package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabOrbitDiscoveryCardExperimentContextSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String experiment();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String key();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String variant();
}
