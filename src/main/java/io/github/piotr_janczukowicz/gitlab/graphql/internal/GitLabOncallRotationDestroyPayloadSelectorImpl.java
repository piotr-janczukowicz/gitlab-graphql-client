package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIncidentManagementOncallRotationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOncallRotationDestroyPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOncallRotationDestroyPayloadSelectorImpl implements GitLabOncallRotationDestroyPayloadSelector {

    private final Cursor cursor;

    GitLabOncallRotationDestroyPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R oncallRotation(
            final Function<GitLabIncidentManagementOncallRotationSelector, R> selection) {
        return cursor.object(
                "oncallRotation",
                child -> selection.apply(new GitLabIncidentManagementOncallRotationSelectorImpl(child)));
    }
}
