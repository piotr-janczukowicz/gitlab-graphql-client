package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskCriteriaFileSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskCriteriaLayer;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestRiskCriteriaFileSelectorImpl implements GitLabMergeRequestRiskCriteriaFileSelector {

    private final Cursor cursor;

    GitLabMergeRequestRiskCriteriaFileSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String commitSha() {
        return cursor.requiredScalar("commitSha", LeafType.STRING);
    }

    @Override
    public GitLabMergeRequestRiskCriteriaLayer layer() {
        return cursor.requiredScalar(
                "layer",
                LeafType.ofEnum(GitLabMergeRequestRiskCriteriaLayer::of, GitLabMergeRequestRiskCriteriaLayer.INSTANCE));
    }

    @Override
    public @Nullable String webPath() {
        return cursor.scalar("webPath", LeafType.STRING);
    }
}
