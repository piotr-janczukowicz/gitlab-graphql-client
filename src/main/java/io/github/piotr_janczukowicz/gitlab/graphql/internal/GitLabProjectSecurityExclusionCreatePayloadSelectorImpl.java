package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecurityExclusionCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecurityExclusionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProjectSecurityExclusionCreatePayloadSelectorImpl
        implements GitLabProjectSecurityExclusionCreatePayloadSelector {

    private final Cursor cursor;

    GitLabProjectSecurityExclusionCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R securityExclusion(
            final Function<GitLabProjectSecurityExclusionSelector, R> selection) {
        return cursor.object(
                "securityExclusion", child -> selection.apply(new GitLabProjectSecurityExclusionSelectorImpl(child)));
    }
}
