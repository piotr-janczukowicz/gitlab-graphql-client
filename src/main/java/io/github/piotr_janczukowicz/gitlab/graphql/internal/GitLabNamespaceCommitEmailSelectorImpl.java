package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEmailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceCommitEmailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabNamespaceCommitEmailSelectorImpl implements GitLabNamespaceCommitEmailSelector {

    private final Cursor cursor;

    GitLabNamespaceCommitEmailSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R email(final Function<GitLabEmailSelector, R> selection) {
        return cursor.requiredObject("email", child -> selection.apply(new GitLabEmailSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R namespace(final Function<GitLabNamespaceSelector, R> selection) {
        return cursor.requiredObject("namespace", child -> selection.apply(new GitLabNamespaceSelectorImpl(child)));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
