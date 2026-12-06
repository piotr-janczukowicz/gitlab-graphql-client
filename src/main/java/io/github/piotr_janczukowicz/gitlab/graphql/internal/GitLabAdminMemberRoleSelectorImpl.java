package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAdminMemberRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableAdminPermissionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLdapAdminRoleLinkSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAdminMemberRoleSelectorImpl implements GitLabAdminMemberRoleSelector {

    private final Cursor cursor;

    GitLabAdminMemberRoleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String detailsPath() {
        return cursor.scalar("detailsPath", LeafType.STRING);
    }

    @Override
    public String editPath() {
        return cursor.requiredScalar("editPath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> enabledPermissions(
            final Paging paging, final Function<GitLabCustomizableAdminPermissionSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "enabledPermissions",
                child -> selection.apply(new GitLabCustomizableAdminPermissionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ldapAdminRoleLinks(
            final Paging paging, final Function<GitLabLdapAdminRoleLinkSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "ldapAdminRoleLinks",
                child -> selection.apply(new GitLabLdapAdminRoleLinkSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable Integer usersCount() {
        return cursor.scalar("usersCount", LeafType.INT);
    }
}
