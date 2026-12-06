package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabMlModelSelector {

    <R extends @Nullable Object> R links(Function<GitLabMlModelLinksSelector, R> selection);

    <R extends @Nullable Object> @Nullable R author(Function<GitLabUserCoreSelector, R> selection);

    @Nullable Integer candidateCount();

    <R extends @Nullable Object> Connection<R> candidates(
            Paging paging, Function<GitLabMlCandidateSelector, R> selection);

    Instant createdAt();

    @Nullable String defaultExperimentPath();

    @Nullable String description();

    @Nullable String descriptionHtml();

    String id();

    <R extends @Nullable Object> @Nullable R latestVersion(Function<GitLabMlModelVersionSelector, R> selection);

    String name();

    <R extends @Nullable Object> @Nullable R version(
            GitLabMlModelVersionFilter filter, Function<GitLabMlModelVersionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R version(Function<GitLabMlModelVersionSelector, R> selection);

    @Nullable Integer versionCount();

    <R extends @Nullable Object> Connection<R> versions(
            Paging paging, GitLabMlModelVersionsFilter filter, Function<GitLabMlModelVersionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> versions(
            Paging paging, Function<GitLabMlModelVersionSelector, R> selection);
}
