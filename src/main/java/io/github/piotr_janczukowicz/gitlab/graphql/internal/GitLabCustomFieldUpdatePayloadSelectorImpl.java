package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCustomFieldUpdatePayloadSelectorImpl implements GitLabCustomFieldUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabCustomFieldUpdatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R customField(
            final Function<GitLabCustomFieldSelector, R> selection) {
        return cursor.object("customField", child -> selection.apply(new GitLabCustomFieldSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
