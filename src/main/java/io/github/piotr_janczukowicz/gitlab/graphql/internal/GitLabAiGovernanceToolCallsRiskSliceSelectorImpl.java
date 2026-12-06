package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceToolCallsRiskSliceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceToolRisk;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabAiGovernanceToolCallsRiskSliceSelectorImpl implements GitLabAiGovernanceToolCallsRiskSliceSelector {

    private final Cursor cursor;

    GitLabAiGovernanceToolCallsRiskSliceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int count() {
        return cursor.requiredScalar("count", LeafType.INT);
    }

    @Override
    public GitLabAiGovernanceToolRisk risk() {
        return cursor.requiredScalar(
                "risk", LeafType.ofEnum(GitLabAiGovernanceToolRisk::of, GitLabAiGovernanceToolRisk.READ));
    }
}
