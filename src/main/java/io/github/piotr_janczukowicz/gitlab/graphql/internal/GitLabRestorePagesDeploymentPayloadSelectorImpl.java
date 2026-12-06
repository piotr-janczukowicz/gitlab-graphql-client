package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPagesDeploymentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRestorePagesDeploymentPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabRestorePagesDeploymentPayloadSelectorImpl implements GitLabRestorePagesDeploymentPayloadSelector {

    private final Cursor cursor;

    GitLabRestorePagesDeploymentPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> R pagesDeployment(final Function<GitLabPagesDeploymentSelector, R> selection) {
        return cursor.requiredObject(
                "pagesDeployment", child -> selection.apply(new GitLabPagesDeploymentSelectorImpl(child)));
    }
}
