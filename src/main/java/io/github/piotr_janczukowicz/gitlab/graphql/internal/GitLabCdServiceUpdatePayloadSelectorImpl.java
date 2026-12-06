package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdServiceUpdatePayloadSelectorImpl implements GitLabCdServiceUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabCdServiceUpdatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R service(final Function<GitLabCdServiceSelector, R> selection) {
        return cursor.object("service", child -> selection.apply(new GitLabCdServiceSelectorImpl(child)));
    }
}
