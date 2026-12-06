package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestMergeabilityCheckSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeabilityCheckIdentifier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeabilityCheckStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabMergeRequestMergeabilityCheckSelectorImpl implements GitLabMergeRequestMergeabilityCheckSelector {

    private final Cursor cursor;

    GitLabMergeRequestMergeabilityCheckSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabMergeabilityCheckIdentifier identifier() {
        return cursor.requiredScalar(
                "identifier",
                LeafType.ofEnum(GitLabMergeabilityCheckIdentifier::of, GitLabMergeabilityCheckIdentifier.NOT_OPEN));
    }

    @Override
    public GitLabMergeabilityCheckStatus status() {
        return cursor.requiredScalar(
                "status", LeafType.ofEnum(GitLabMergeabilityCheckStatus::of, GitLabMergeabilityCheckStatus.SUCCESS));
    }
}
