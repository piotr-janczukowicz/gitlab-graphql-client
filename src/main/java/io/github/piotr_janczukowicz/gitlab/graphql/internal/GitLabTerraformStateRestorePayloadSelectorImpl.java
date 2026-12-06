package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformStateRestorePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformStateSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTerraformStateRestorePayloadSelectorImpl implements GitLabTerraformStateRestorePayloadSelector {

    private final Cursor cursor;

    GitLabTerraformStateRestorePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R terraformState(
            final Function<GitLabTerraformStateSelector, R> selection) {
        return cursor.object("terraformState", child -> selection.apply(new GitLabTerraformStateSelectorImpl(child)));
    }
}
