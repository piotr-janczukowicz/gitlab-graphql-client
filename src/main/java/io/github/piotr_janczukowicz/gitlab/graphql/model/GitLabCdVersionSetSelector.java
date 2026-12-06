package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCdVersionSetSelector {

    <R extends @Nullable Object> @Nullable R application(Function<GitLabCdApplicationSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R author(Function<GitLabUserCoreSelector, R> selection);

    Instant createdAt();

    @Nullable String description();

    @Nullable String entriesDigest();

    String id();

    String name();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> rollouts(
            Paging paging, GitLabCdVersionSetRolloutsFilter filter, Function<GitLabCdRolloutSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> rollouts(Paging paging, Function<GitLabCdRolloutSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabCdVersionSetStatus status();

    Instant updatedAt();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> versionSetEntries(
            Paging paging, Function<GitLabCdVersionSetEntrySelector, R> selection);
}
