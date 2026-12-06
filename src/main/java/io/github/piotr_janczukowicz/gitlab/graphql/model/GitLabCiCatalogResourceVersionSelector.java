package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCiCatalogResourceVersionSelector {

    <R extends @Nullable Object> @Nullable R author(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> @Nullable R commit(Function<GitLabCommitSelector, R> selection);

    <R extends @Nullable Object> Connection<R> components(
            Paging paging, Function<GitLabCiCatalogResourceComponentSelector, R> selection);

    @Nullable Instant createdAt();

    String id();

    @Nullable String name();

    @Nullable String path();

    @Nullable String readme();

    @Nullable String readmeHtml();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Instant releasedAt();

    <R extends @Nullable Object> @Nullable R semver(Function<GitLabCiCatalogResourceSemverSelector, R> selection);
}
