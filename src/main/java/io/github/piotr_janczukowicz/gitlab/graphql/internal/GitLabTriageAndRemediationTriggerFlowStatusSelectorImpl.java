package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTriggerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTriageAndRemediationFlowStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTriageAndRemediationTriggerFlowStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabTriageAndRemediationTriggerFlowStatusSelectorImpl
        implements GitLabTriageAndRemediationTriggerFlowStatusSelector {

    private final Cursor cursor;

    GitLabTriageAndRemediationTriggerFlowStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String flowName() {
        return cursor.scalar("flowName", LeafType.STRING);
    }

    @Override
    public GitLabTriageAndRemediationFlowStatus flowStatus() {
        return cursor.requiredScalar(
                "flowStatus",
                LeafType.ofEnum(
                        GitLabTriageAndRemediationFlowStatus::of, GitLabTriageAndRemediationFlowStatus.AVAILABLE));
    }

    @Override
    public GitLabScanProfileTriggerType triggerType() {
        return cursor.requiredScalar(
                "triggerType",
                LeafType.ofEnum(
                        GitLabScanProfileTriggerType::of, GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE));
    }
}
