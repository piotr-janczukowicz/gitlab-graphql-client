package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFindingCustomRiskScoresSetErrorSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabFindingCustomRiskScoresSetErrorSelectorImpl implements GitLabFindingCustomRiskScoresSetErrorSelector {

    private final Cursor cursor;

    GitLabFindingCustomRiskScoresSetErrorSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String code() {
        return cursor.requiredScalar("code", LeafType.STRING);
    }

    @Override
    public @Nullable String findingUuid() {
        return cursor.scalar("findingUuid", LeafType.STRING);
    }

    @Override
    public String message() {
        return cursor.requiredScalar("message", LeafType.STRING);
    }
}
