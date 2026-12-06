package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberApprovalSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMemberApprovalSelectorImpl implements GitLabMemberApprovalSelector {

    private final Cursor cursor;

    GitLabMemberApprovalSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R member(final Function<GitLabMemberInterfaceSelector, R> selection) {
        return cursor.object("member", child -> selection.apply(new GitLabMemberInterfaceSelectorImpl(child)));
    }

    @Override
    public @Nullable String memberRoleId() {
        return cursor.scalar("memberRoleId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R newAccessLevel(
            final Function<GitLabAccessLevelSelector, R> selection) {
        return cursor.object("newAccessLevel", child -> selection.apply(new GitLabAccessLevelSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R oldAccessLevel(
            final Function<GitLabAccessLevelSelector, R> selection) {
        return cursor.object("oldAccessLevel", child -> selection.apply(new GitLabAccessLevelSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R requestedBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("requestedBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R reviewedBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("reviewedBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable String status() {
        return cursor.scalar("status", LeafType.STRING);
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
