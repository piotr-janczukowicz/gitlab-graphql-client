package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableResourceLinkDestroyPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuableResourceLinkSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabIssuableResourceLinkDestroyPayloadSelectorImpl
        implements GitLabIssuableResourceLinkDestroyPayloadSelector {

    private final Cursor cursor;

    GitLabIssuableResourceLinkDestroyPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R issuableResourceLink(
            final Function<GitLabIssuableResourceLinkSelector, R> selection) {
        return cursor.object(
                "issuableResourceLink", child -> selection.apply(new GitLabIssuableResourceLinkSelectorImpl(child)));
    }
}
