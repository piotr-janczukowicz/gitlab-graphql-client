package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAdminMemberRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLdapAdminRoleLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLdapAdminRoleSyncStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLdapProviderSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabLdapAdminRoleLinkSelectorImpl implements GitLabLdapAdminRoleLinkSelector {

    private final Cursor cursor;

    GitLabLdapAdminRoleLinkSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R adminMemberRole(final Function<GitLabAdminMemberRoleSelector, R> selection) {
        return cursor.requiredObject(
                "adminMemberRole", child -> selection.apply(new GitLabAdminMemberRoleSelectorImpl(child)));
    }

    @Override
    public @Nullable String cn() {
        return cursor.scalar("cn", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String filter() {
        return cursor.scalar("filter", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Instant lastSuccessfulSyncAt() {
        return cursor.scalar("lastSuccessfulSyncAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R provider(final Function<GitLabLdapProviderSelector, R> selection) {
        return cursor.requiredObject("provider", child -> selection.apply(new GitLabLdapProviderSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant syncEndedAt() {
        return cursor.scalar("syncEndedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String syncError() {
        return cursor.scalar("syncError", LeafType.STRING);
    }

    @Override
    public @Nullable Instant syncStartedAt() {
        return cursor.scalar("syncStartedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitLabLdapAdminRoleSyncStatus syncStatus() {
        return cursor.scalar(
                "syncStatus",
                LeafType.ofEnum(GitLabLdapAdminRoleSyncStatus::of, GitLabLdapAdminRoleSyncStatus.NEVER_SYNCED));
    }
}
