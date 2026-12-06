package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceCommitEmailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserSetNamespaceCommitEmailPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUserSetNamespaceCommitEmailPayloadSelectorImpl
        implements GitLabUserSetNamespaceCommitEmailPayloadSelector {

    private final Cursor cursor;

    GitLabUserSetNamespaceCommitEmailPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R namespaceCommitEmail(
            final Function<GitLabNamespaceCommitEmailSelector, R> selection) {
        return cursor.object(
                "namespaceCommitEmail", child -> selection.apply(new GitLabNamespaceCommitEmailSelectorImpl(child)));
    }
}
