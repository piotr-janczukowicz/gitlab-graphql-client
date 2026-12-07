package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTriggerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTriageAndRemediationTriggerCreditEstimateSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabTriageAndRemediationTriggerCreditEstimateSelectorImpl
        implements GitLabTriageAndRemediationTriggerCreditEstimateSelector {

    private final Cursor cursor;

    GitLabTriageAndRemediationTriggerCreditEstimateSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer credits() {
        return cursor.scalar("credits", LeafType.INT);
    }

    @Override
    public @Nullable Integer runs() {
        return cursor.scalar("runs", LeafType.INT);
    }

    @Override
    public GitLabScanProfileTriggerType triggerType() {
        return cursor.requiredScalar(
                "triggerType",
                LeafType.ofEnum(
                        GitLabScanProfileTriggerType::of, GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE));
    }
}
