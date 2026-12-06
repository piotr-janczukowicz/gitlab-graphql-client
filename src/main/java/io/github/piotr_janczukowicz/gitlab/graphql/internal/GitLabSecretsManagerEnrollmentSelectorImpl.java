package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerEnrollmentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecretsManagerEnrollmentSelectorImpl implements GitLabSecretsManagerEnrollmentSelector {

    private final Cursor cursor;

    GitLabSecretsManagerEnrollmentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean beta() {
        return cursor.requiredScalar("beta", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R namespace(final Function<GitLabNamespaceSelector, R> selection) {
        return cursor.requiredObject("namespace", child -> selection.apply(new GitLabNamespaceSelectorImpl(child)));
    }
}
