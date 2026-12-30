package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiBackgroundToolPermission;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolActionType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolPermission;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolRuleAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolSource;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiToolRuleSelectorImpl implements GitLabAiToolRuleSelector {

    private final Cursor cursor;

    GitLabAiToolRuleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabAiToolActionType actionType() {
        return cursor.requiredScalar(
                "actionType", LeafType.ofEnum(GitLabAiToolActionType::of, GitLabAiToolActionType.READ));
    }

    @Override
    public @Nullable GitLabAiBackgroundToolPermission backgroundAccess() {
        return cursor.scalar(
                "backgroundAccess",
                LeafType.ofEnum(GitLabAiBackgroundToolPermission::of, GitLabAiBackgroundToolPermission.ALLOW));
    }

    @Override
    public String category() {
        return cursor.requiredScalar("category", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R configuredAccess(
            final Function<GitLabAiToolRuleAccessSelector, R> selection) {
        return cursor.requiredObject(
                "configuredAccess", child -> selection.apply(new GitLabAiToolRuleAccessSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R defaultAccess(final Function<GitLabAiToolRuleAccessSelector, R> selection) {
        return cursor.requiredObject(
                "defaultAccess", child -> selection.apply(new GitLabAiToolRuleAccessSelectorImpl(child)));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabAiToolPermission externalSurfaceAccess() {
        return cursor.scalar(
                "externalSurfaceAccess", LeafType.ofEnum(GitLabAiToolPermission::of, GitLabAiToolPermission.ALLOW));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabAiToolPermission localAccess() {
        return cursor.scalar("localAccess", LeafType.ofEnum(GitLabAiToolPermission::of, GitLabAiToolPermission.ALLOW));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public GitLabAiToolSource source() {
        return cursor.requiredScalar("source", LeafType.ofEnum(GitLabAiToolSource::of, GitLabAiToolSource.GITLAB));
    }

    @Override
    public @Nullable GitLabAiToolPermission webAccess() {
        return cursor.scalar("webAccess", LeafType.ofEnum(GitLabAiToolPermission::of, GitLabAiToolPermission.ALLOW));
    }
}
