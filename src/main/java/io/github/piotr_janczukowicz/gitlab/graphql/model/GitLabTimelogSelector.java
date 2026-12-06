package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabTimelogSelector {

    String id();

    <R extends @Nullable Object> @Nullable R issue(Function<GitLabIssueSelector, R> selection);

    <R extends @Nullable Object> @Nullable R mergeRequest(Function<GitLabMergeRequestSelector, R> selection);

    <R extends @Nullable Object> @Nullable R note(Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    @Nullable Instant spentAt();

    @Nullable String summary();

    int timeSpent();

    <R extends @Nullable Object> R user(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> R userPermissions(Function<GitLabTimelogPermissionsSelector, R> selection);
}
