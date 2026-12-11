package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiBackgroundToolPermission;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolPermission;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolRuleAccessSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabAiToolRuleAccessSelectorImpl implements GitLabAiToolRuleAccessSelector {

    private final Cursor cursor;

    GitLabAiToolRuleAccessSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabAiBackgroundToolPermission backgroundAccess() {
        return cursor.scalar(
                "backgroundAccess",
                LeafType.ofEnum(GitLabAiBackgroundToolPermission::of, GitLabAiBackgroundToolPermission.ALLOW));
    }

    @Override
    public @Nullable GitLabAiToolPermission externalSurfaceAccess() {
        return cursor.scalar(
                "externalSurfaceAccess", LeafType.ofEnum(GitLabAiToolPermission::of, GitLabAiToolPermission.ALLOW));
    }

    @Override
    public @Nullable GitLabAiToolPermission localAccess() {
        return cursor.scalar("localAccess", LeafType.ofEnum(GitLabAiToolPermission::of, GitLabAiToolPermission.ALLOW));
    }

    @Override
    public @Nullable GitLabAiToolPermission webAccess() {
        return cursor.scalar("webAccess", LeafType.ofEnum(GitLabAiToolPermission::of, GitLabAiToolPermission.ALLOW));
    }
}
