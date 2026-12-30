package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabOrbitNamespaceSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R access(Function<GitLabOrbitAccessSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R discoveryCard(
            GitLabOrbitDiscoveryCardPage page, Function<GitLabOrbitDiscoveryCardSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean enabled();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Instant enabledAt();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R indexing(Function<GitLabOrbitIndexingSelector, R> selection);

    <R extends @Nullable Object> @Nullable R indexingStatus(Function<GitLabOrbitIndexingStatusSelector, R> selection);

    <R extends @Nullable Object> @Nullable R itemCounts(Function<GitLabOrbitItemCountsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R trial(Function<GitLabOrbitTrialSelector, R> selection);
}
