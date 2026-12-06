package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRefreshStandardsAdherenceChecksPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabStandardsAdherenceChecksStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabRefreshStandardsAdherenceChecksPayloadSelectorImpl
        implements GitLabRefreshStandardsAdherenceChecksPayloadSelector {

    private final Cursor cursor;

    GitLabRefreshStandardsAdherenceChecksPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R adherenceChecksStatus(
            final Function<GitLabStandardsAdherenceChecksStatusSelector, R> selection) {
        return cursor.object(
                "adherenceChecksStatus",
                child -> selection.apply(new GitLabStandardsAdherenceChecksStatusSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
