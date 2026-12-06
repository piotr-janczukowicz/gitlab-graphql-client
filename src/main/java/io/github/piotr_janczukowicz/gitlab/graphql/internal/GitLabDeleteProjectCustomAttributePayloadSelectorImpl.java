package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomAttributeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeleteProjectCustomAttributePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDeleteProjectCustomAttributePayloadSelectorImpl
        implements GitLabDeleteProjectCustomAttributePayloadSelector {

    private final Cursor cursor;

    GitLabDeleteProjectCustomAttributePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R customAttribute(
            final Function<GitLabCustomAttributeSelector, R> selection) {
        return cursor.object("customAttribute", child -> selection.apply(new GitLabCustomAttributeSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
