package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSecretsManagerEnrollPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerEnrollmentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabNamespaceSecretsManagerEnrollPayloadSelectorImpl
        implements GitLabNamespaceSecretsManagerEnrollPayloadSelector {

    private final Cursor cursor;

    GitLabNamespaceSecretsManagerEnrollPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R enrollment(
            final Function<GitLabSecretsManagerEnrollmentSelector, R> selection) {
        return cursor.object(
                "enrollment", child -> selection.apply(new GitLabSecretsManagerEnrollmentSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
