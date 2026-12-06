package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabContainerRepositoryDetailsSelector {

    Instant createdAt();

    @Nullable GitLabContainerRepositoryCleanupStatus expirationPolicyCleanupStatus();

    @Nullable Instant expirationPolicyStartedAt();

    String id();

    @Nullable Integer lastCleanupDeletedTagsCount();

    @Nullable Instant lastPublishedAt();

    String location();

    @Nullable String manifest(String reference);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.0")
    String migrationState();

    String name();

    String path();

    <R extends @Nullable Object> R project(Function<GitLabProjectSelector, R> selection);

    boolean protectionRuleExists();

    @Nullable Double size();

    @Nullable GitLabContainerRepositoryStatus status();

    <R extends @Nullable Object> @Nullable R tagDetails(
            String name, Function<GitLabContainerRepositoryTagDetailsSelector, R> selection);

    <R extends @Nullable Object> Connection<R> tags(
            Paging paging,
            GitLabContainerRepositoryDetailsTagsFilter filter,
            Function<GitLabContainerRepositoryTagSelector, R> selection);

    <R extends @Nullable Object> Connection<R> tags(
            Paging paging, Function<GitLabContainerRepositoryTagSelector, R> selection);

    int tagsCount();

    Instant updatedAt();

    <R extends @Nullable Object> R userPermissions(Function<GitLabContainerRepositoryPermissionsSelector, R> selection);
}
