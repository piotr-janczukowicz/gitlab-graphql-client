package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabMavenLocalUpstreamSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int cacheValidityHours();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R localGroup(
            Function<GitLabMavenLocalUpstreamTargetGroupSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R localProject(
            Function<GitLabMavenLocalUpstreamTargetProjectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int metadataCacheValidityHours();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String name();
}
