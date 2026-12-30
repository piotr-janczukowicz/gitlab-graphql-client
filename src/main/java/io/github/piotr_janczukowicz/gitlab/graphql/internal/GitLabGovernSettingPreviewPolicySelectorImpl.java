package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernSettingPreviewPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernSettingPreviewState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabGovernSettingPreviewPolicySelectorImpl implements GitLabGovernSettingPreviewPolicySelector {

    private final Cursor cursor;

    GitLabGovernSettingPreviewPolicySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabJson expected() {
        return cursor.scalar("expected", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String message() {
        return cursor.scalar("message", LeafType.STRING);
    }

    @Override
    public String mode() {
        return cursor.requiredScalar("mode", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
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

    @Override
    public @Nullable String webPath() {
        return cursor.scalar("webPath", LeafType.STRING);
    }
}
