package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSourceUserKeepAsPlaceholderPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabImportSourceUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabImportSourceUserKeepAsPlaceholderPayloadSelectorImpl
        implements GitLabImportSourceUserKeepAsPlaceholderPayloadSelector {

    private final Cursor cursor;

    GitLabImportSourceUserKeepAsPlaceholderPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R importSourceUser(
            final Function<GitLabImportSourceUserSelector, R> selection) {
        return cursor.object(
                "importSourceUser", child -> selection.apply(new GitLabImportSourceUserSelectorImpl(child)));
    }
}
