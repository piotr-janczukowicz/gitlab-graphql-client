package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabGroupMemberSelector {

    <R extends @Nullable Object> @Nullable R accessLevel(Function<GitLabAccessLevelSelector, R> selection);

    @Nullable Instant createdAt();

    <R extends @Nullable Object> @Nullable R createdBy(Function<GitLabUserCoreSelector, R> selection);

    @Nullable Instant expiresAt();

    <R extends @Nullable Object> @Nullable R group(Function<GitLabGroupSelector, R> selection);

    String id();

    <R extends @Nullable Object> @Nullable R mergeRequestInteraction(
            String id, Function<GitLabUserMergeRequestInteractionSelector, R> selection);

    @Nullable String notificationEmail();

    @Nullable Instant updatedAt();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> R userPermissions(Function<GitLabGroupMemberPermissionsSelector, R> selection);
}
