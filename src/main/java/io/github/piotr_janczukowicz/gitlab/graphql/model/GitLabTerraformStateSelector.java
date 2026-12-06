package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabTerraformStateSelector {

    Instant createdAt();

    @Nullable Instant deletedAt();

    String id();

    <R extends @Nullable Object> @Nullable R latestVersion(Function<GitLabTerraformStateVersionSelector, R> selection);

    @Nullable Instant lockedAt();

    <R extends @Nullable Object> @Nullable R lockedByUser(Function<GitLabUserCoreSelector, R> selection);

    String name();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Instant permanentDeletionAt();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean protectionRuleExists();

    Instant updatedAt();

    <R extends @Nullable Object> Connection<R> versions(
            Paging paging, Function<GitLabTerraformStateVersionSelector, R> selection);
}
