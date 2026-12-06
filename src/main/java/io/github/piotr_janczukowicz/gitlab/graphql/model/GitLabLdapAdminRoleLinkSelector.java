package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabLdapAdminRoleLinkSelector {

    <R extends @Nullable Object> R adminMemberRole(Function<GitLabAdminMemberRoleSelector, R> selection);

    @Nullable String cn();

    Instant createdAt();

    @Nullable String filter();

    String id();

    @Nullable Instant lastSuccessfulSyncAt();

    <R extends @Nullable Object> R provider(Function<GitLabLdapProviderSelector, R> selection);

    @Nullable Instant syncEndedAt();

    @Nullable String syncError();

    @Nullable Instant syncStartedAt();

    @Nullable GitLabLdapAdminRoleSyncStatus syncStatus();
}
