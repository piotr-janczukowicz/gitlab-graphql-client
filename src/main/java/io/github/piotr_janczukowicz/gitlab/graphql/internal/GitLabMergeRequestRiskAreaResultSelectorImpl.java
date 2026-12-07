package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskAreaResultSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskAreaResultStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskCriteriaLayer;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskLevel;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestRiskAreaResultSelectorImpl implements GitLabMergeRequestRiskAreaResultSelector {

    private final Cursor cursor;

    GitLabMergeRequestRiskAreaResultSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabMergeRequestRiskLevel assessedRiskLevel() {
        return cursor.scalar(
                "assessedRiskLevel", LeafType.ofEnum(GitLabMergeRequestRiskLevel::of, GitLabMergeRequestRiskLevel.LOW));
    }

    @Override
    public @Nullable Integer filesCount() {
        return cursor.scalar("filesCount", LeafType.INT);
    }

    @Override
    public GitLabMergeRequestRiskCriteriaLayer layer() {
        return cursor.requiredScalar(
                "layer",
                LeafType.ofEnum(GitLabMergeRequestRiskCriteriaLayer::of, GitLabMergeRequestRiskCriteriaLayer.INSTANCE));
    }

    @Override
    public @Nullable GitLabMergeRequestRiskLevel minimumLevel() {
        return cursor.scalar(
                "minimumLevel", LeafType.ofEnum(GitLabMergeRequestRiskLevel::of, GitLabMergeRequestRiskLevel.LOW));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String reason() {
        return cursor.scalar("reason", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabMergeRequestRiskLevel riskLevel() {
        return cursor.scalar(
                "riskLevel", LeafType.ofEnum(GitLabMergeRequestRiskLevel::of, GitLabMergeRequestRiskLevel.LOW));
    }

    @Override
    public GitLabMergeRequestRiskAreaResultStatus status() {
        return cursor.requiredScalar(
                "status",
                LeafType.ofEnum(
                        GitLabMergeRequestRiskAreaResultStatus::of, GitLabMergeRequestRiskAreaResultStatus.ASSESSED));
    }
}
