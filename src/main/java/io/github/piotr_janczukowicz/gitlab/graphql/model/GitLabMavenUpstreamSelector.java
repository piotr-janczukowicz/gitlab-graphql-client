package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabMavenUpstreamSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int cacheValidityHours();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String description();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int metadataCacheValidityHours();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String name();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int registriesCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int rulesCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String url();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String username();
}
