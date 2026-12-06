package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDiscussionSelector {

    Instant createdAt();

    String id();

    <R extends @Nullable Object> @Nullable R noteable(Function<GitLabNoteableTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> notes(Paging paging, Function<GitLabNoteSelector, R> selection);

    String replyId();

    boolean resolvable();

    boolean resolved();

    @Nullable Instant resolvedAt();

    <R extends @Nullable Object> @Nullable R resolvedBy(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> List<R> truncatedDiffLines(Function<GitLabDiffLineSelector, R> selection);

    <R extends @Nullable Object> R userPermissions(Function<GitLabDiscussionPermissionsSelector, R> selection);
}
