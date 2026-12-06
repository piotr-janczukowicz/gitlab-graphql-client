package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitServiceComponentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitServiceState;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabOrbitServiceComponentSelectorImpl implements GitLabOrbitServiceComponentSelector {

    private final Cursor cursor;

    GitLabOrbitServiceComponentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public GitLabOrbitServiceState state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitLabOrbitServiceState::of, GitLabOrbitServiceState.HEALTHY));
    }
}
