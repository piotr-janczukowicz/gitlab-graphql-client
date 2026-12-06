package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskContributionKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskContributionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestRiskContributionSelectorImpl implements GitLabMergeRequestRiskContributionSelector {

    private final Cursor cursor;

    GitLabMergeRequestRiskContributionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public double contribution() {
        return cursor.requiredScalar("contribution", LeafType.FLOAT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String evidence() {
        return cursor.scalar("evidence", LeafType.STRING);
    }

    @Override
    public String identifier() {
        return cursor.requiredScalar("identifier", LeafType.STRING);
    }

    @Override
    public GitLabMergeRequestRiskContributionKind kind() {
        return cursor.requiredScalar(
                "kind",
                LeafType.ofEnum(
                        GitLabMergeRequestRiskContributionKind::of, GitLabMergeRequestRiskContributionKind.SIGNAL));
    }
}
