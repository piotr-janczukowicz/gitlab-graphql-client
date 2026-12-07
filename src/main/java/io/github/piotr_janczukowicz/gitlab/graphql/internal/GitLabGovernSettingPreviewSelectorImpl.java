package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernSettingPreviewPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernSettingPreviewSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernSettingPreviewState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGovernSettingPreviewSelectorImpl implements GitLabGovernSettingPreviewSelector {

    private final Cursor cursor;

    GitLabGovernSettingPreviewSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabJson actual() {
        return cursor.scalar("actual", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public @Nullable GitLabJson expected() {
        return cursor.scalar("expected", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public List<String> messages() {
        return cursor.requiredScalarList("messages", LeafType.STRING);
    }

    @Override
    public boolean overlapped() {
        return cursor.requiredScalar("overlapped", LeafType.BOOLEAN);
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> policies(
            final Function<GitLabGovernSettingPreviewPolicySelector, R> selection) {
        return cursor.requiredList(
                "policies", child -> selection.apply(new GitLabGovernSettingPreviewPolicySelectorImpl(child)));
    }

    @Override
    public GitLabGovernSettingPreviewState state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitLabGovernSettingPreviewState::of, GitLabGovernSettingPreviewState.LOCKED));
    }

    @Override
    public boolean violated() {
        return cursor.requiredScalar("violated", LeafType.BOOLEAN);
    }
}
