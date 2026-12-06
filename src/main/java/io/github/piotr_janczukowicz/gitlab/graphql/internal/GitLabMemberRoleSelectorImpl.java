package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableStandardPermissionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMemberRoleSelectorImpl implements GitLabMemberRoleSelector {

    private final Cursor cursor;

    GitLabMemberRoleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R baseAccessLevel(final Function<GitLabAccessLevelSelector, R> selection) {
        return cursor.requiredObject(
                "baseAccessLevel", child -> selection.apply(new GitLabAccessLevelSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> List<R> dependentSecurityPolicies(
            final Function<GitLabApprovalPolicySelector, R> selection) {
        return cursor.list(
                "dependentSecurityPolicies", child -> selection.apply(new GitLabApprovalPolicySelectorImpl(child)));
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
            final Paging paging, final Function<GitLabCustomizableStandardPermissionSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "enabledPermissions",
                child -> selection.apply(new GitLabCustomizableStandardPermissionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Integer membersCount() {
        return cursor.scalar("membersCount", LeafType.INT);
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
