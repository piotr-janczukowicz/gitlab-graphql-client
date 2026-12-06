package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelogPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelogSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTimelogSelectorImpl implements GitLabTimelogSelector {

    private final Cursor cursor;

    GitLabTimelogSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issue(final Function<GitLabIssueSelector, R> selection) {
        return cursor.object("issue", child -> selection.apply(new GitLabIssueSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeRequest(
            final Function<GitLabMergeRequestSelector, R> selection) {
        return cursor.object("mergeRequest", child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R note(final Function<GitLabNoteSelector, R> selection) {
        return cursor.object("note", child -> selection.apply(new GitLabNoteSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant spentAt() {
        return cursor.scalar("spentAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String summary() {
        return cursor.scalar("summary", LeafType.STRING);
    }

    @Override
    public int timeSpent() {
        return cursor.requiredScalar("timeSpent", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.requiredObject("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabTimelogPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabTimelogPermissionsSelectorImpl(child)));
    }
}
