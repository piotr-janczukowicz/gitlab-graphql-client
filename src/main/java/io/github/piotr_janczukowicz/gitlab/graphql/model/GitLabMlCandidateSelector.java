package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabMlCandidateSelector {

    <R extends @Nullable Object> R links(Function<GitLabMlCandidateLinksSelector, R> selection);

    <R extends @Nullable Object> @Nullable R ciJob(Function<GitLabCiJobSelector, R> selection);

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R creator(Function<GitLabUserCoreSelector, R> selection);

    String eid();

    String id();

    int iid();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> latestMetrics(
            Paging paging, Function<GitLabMlCandidateLatestMetricSelector, R> selection);

    <R extends @Nullable Object> Connection<R> metadata(
            Paging paging, Function<GitLabMlCandidateMetadataSelector, R> selection);

    <R extends @Nullable Object> Connection<R> metrics(
            Paging paging,
            GitLabMlCandidateMetricsFilter filter,
            Function<GitLabMlCandidateMetricSelector, R> selection);

    <R extends @Nullable Object> Connection<R> metrics(
            Paging paging, Function<GitLabMlCandidateMetricSelector, R> selection);

    @Nullable String name();

    <R extends @Nullable Object> Connection<R> params(
            Paging paging, Function<GitLabMlCandidateParamSelector, R> selection);

    @Nullable String status();
}
