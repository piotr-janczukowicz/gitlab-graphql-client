package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabReleaseSelector {

    <R extends @Nullable Object> @Nullable R assets(Function<GitLabReleaseAssetsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R author(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> @Nullable R commit(Function<GitLabCommitSelector, R> selection);

    @Nullable Instant createdAt();

    @Nullable String description();

    @Nullable String descriptionHtml();

    <R extends @Nullable Object> Connection<R> evidences(
            Paging paging, Function<GitLabReleaseEvidenceSelector, R> selection);

    @Nullable Boolean historicalRelease();

    String id();

    <R extends @Nullable Object> @Nullable R links(Function<GitLabReleaseLinksSelector, R> selection);

    <R extends @Nullable Object> Connection<R> milestones(
            Paging paging, Function<GitLabMilestoneSelector, R> selection);

    @Nullable String name();

    @Nullable Instant releasedAt();

    @Nullable String tagName();

    @Nullable String tagPath();

    @Nullable Boolean upcomingRelease();
}
