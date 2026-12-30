package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernSettingPreviewSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernSettingsPreviewSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGovernSettingsPreviewSelectorImpl implements GitLabGovernSettingsPreviewSelector {

    private final Cursor cursor;

    GitLabGovernSettingsPreviewSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String error() {
        return cursor.scalar("error", LeafType.STRING);
    }

    @Override
    public List<String> incompletePolicyIds() {
        return cursor.requiredScalarList("incompletePolicyIds", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> settings(
            final Function<GitLabGovernSettingPreviewSelector, R> selection) {
        return cursor.requiredList(
                "settings", child -> selection.apply(new GitLabGovernSettingPreviewSelectorImpl(child)));
    }

    @Override
    public List<String> undecidedPolicyIds() {
        return cursor.requiredScalarList("undecidedPolicyIds", LeafType.STRING);
    }
}
