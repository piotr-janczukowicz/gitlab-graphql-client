package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRefreshFindingTokenStatusPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityFindingTokenStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabRefreshFindingTokenStatusPayloadSelectorImpl
        implements GitLabRefreshFindingTokenStatusPayloadSelector {

    private final Cursor cursor;

    GitLabRefreshFindingTokenStatusPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R findingTokenStatus(
            final Function<GitLabVulnerabilityFindingTokenStatusSelector, R> selection) {
        return cursor.object(
                "findingTokenStatus",
                child -> selection.apply(new GitLabVulnerabilityFindingTokenStatusSelectorImpl(child)));
    }
}
