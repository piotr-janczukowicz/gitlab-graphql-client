package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityCategorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityCategoryUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityCategoryUpdatePayloadSelectorImpl implements GitLabSecurityCategoryUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabSecurityCategoryUpdatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R securityCategory(
            final Function<GitLabSecurityCategorySelector, R> selection) {
        return cursor.object(
                "securityCategory", child -> selection.apply(new GitLabSecurityCategorySelectorImpl(child)));
    }
}
