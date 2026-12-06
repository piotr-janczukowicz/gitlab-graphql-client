package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabContainerRepositorySelector {

    Instant createdAt();

    @Nullable GitLabContainerRepositoryCleanupStatus expirationPolicyCleanupStatus();

    @Nullable Instant expirationPolicyStartedAt();

    String id();

    @Nullable Integer lastCleanupDeletedTagsCount();

    String location();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.0")
    String migrationState();

    String name();

    String path();

    <R extends @Nullable Object> R project(Function<GitLabProjectSelector, R> selection);

    boolean protectionRuleExists();

    @Nullable GitLabContainerRepositoryStatus status();

    int tagsCount();

    Instant updatedAt();

    <R extends @Nullable Object> R userPermissions(Function<GitLabContainerRepositoryPermissionsSelector, R> selection);
}
