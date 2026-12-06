package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingDomainSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingPhase;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitIndexingDomainSelectorImpl implements GitLabOrbitIndexingDomainSelector {

    private final Cursor cursor;

    GitLabOrbitIndexingDomainSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabOrbitIndexingPhase phase() {
        return cursor.scalar(
                "phase", LeafType.ofEnum(GitLabOrbitIndexingPhase::of, GitLabOrbitIndexingPhase.NOT_STARTED));
    }
}
