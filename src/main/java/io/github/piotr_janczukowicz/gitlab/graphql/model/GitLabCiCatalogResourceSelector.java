package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCiCatalogResourceSelector {

    @Nullable Boolean archived();

    @Nullable String description();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String fullPath();

    @Nullable String icon();

    String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int last30DayUsageCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Instant latestReleasedAt();

    @Nullable String name();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> projectComponentUsages(
            Paging paging,
            GitLabCiCatalogResourceProjectComponentUsagesFilter filter,
            Function<GitLabCiCatalogResourceProjectUsageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> projectComponentUsages(
            Paging paging, Function<GitLabCiCatalogResourceProjectUsageSelector, R> selection);

    int starCount();

    @Nullable String starrersPath();

    List<String> topics();

    @Nullable GitLabCiCatalogResourceVerificationLevel verificationLevel();

    <R extends @Nullable Object> Connection<R> versions(
            Paging paging,
            GitLabCiCatalogResourceVersionsFilter filter,
            Function<GitLabCiCatalogResourceVersionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> versions(
            Paging paging, Function<GitLabCiCatalogResourceVersionSelector, R> selection);

    @Nullable GitLabVisibilityLevelsEnum visibilityLevel();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String webPath();
}
