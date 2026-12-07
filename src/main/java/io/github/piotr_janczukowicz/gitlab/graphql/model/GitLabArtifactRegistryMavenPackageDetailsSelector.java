package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabArtifactRegistryMavenPackageDetailsSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String artifactId();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String groupId();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Instant lastDownloadedAt();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R matchingVersionsCount(
            GitLabArtifactRegistryMavenPackageDetailsMatchingVersionsCountFilter filter,
            Function<GitLabArtifactRegistryListCountSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R matchingVersionsCount(
            Function<GitLabArtifactRegistryListCountSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R versionSelection(
            GitLabArtifactRegistryMavenPackageDetailsVersionSelectionFilter filter,
            Function<GitLabArtifactRegistryVersionSelectionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R versionSelection(
            Function<GitLabArtifactRegistryVersionSelectionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> versions(
            Paging paging,
            GitLabArtifactRegistryMavenPackageDetailsVersionsFilter filter,
            Function<GitLabArtifactRegistryVersionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> versions(
            Paging paging, Function<GitLabArtifactRegistryVersionSelector, R> selection);
}
