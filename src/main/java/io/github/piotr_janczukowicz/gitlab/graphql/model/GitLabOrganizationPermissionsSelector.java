package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;

public interface GitLabOrganizationPermissionsSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readCiCdAnalytics();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readCycleAnalytics();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readDora4Analytics();

    boolean readOrganization();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readProAiAnalytics();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean startArtifactCentralTrial();
}
