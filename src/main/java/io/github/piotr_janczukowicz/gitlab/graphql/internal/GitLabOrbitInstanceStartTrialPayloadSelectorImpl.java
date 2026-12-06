package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitInstanceStartTrialPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitInstanceStartTrialPayloadSelectorImpl implements GitLabOrbitInstanceStartTrialPayloadSelector {

    private final Cursor cursor;

    GitLabOrbitInstanceStartTrialPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R access(final Function<GitLabOrbitAccessSelector, R> selection) {
        return cursor.object("access", child -> selection.apply(new GitLabOrbitAccessSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
