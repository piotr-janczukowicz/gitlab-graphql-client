package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDevopsAdoptionEnabledNamespaceSelector {

    <R extends @Nullable Object> @Nullable R displayNamespace(Function<GitLabNamespaceSelector, R> selection);

    String id();

    <R extends @Nullable Object> @Nullable R latestSnapshot(
            Function<GitLabDevopsAdoptionSnapshotSelector, R> selection);

    <R extends @Nullable Object> @Nullable R namespace(Function<GitLabNamespaceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> snapshots(
            Paging paging,
            GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilter filter,
            Function<GitLabDevopsAdoptionSnapshotSelector, R> selection);

    <R extends @Nullable Object> Connection<R> snapshots(
            Paging paging, Function<GitLabDevopsAdoptionSnapshotSelector, R> selection);
}
