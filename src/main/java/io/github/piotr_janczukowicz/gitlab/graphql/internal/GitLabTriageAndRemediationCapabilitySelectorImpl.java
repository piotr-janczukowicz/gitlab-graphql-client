package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTriggerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileRunMode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTriageAndRemediationCapabilitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTriageAndRemediationFlowStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabTriageAndRemediationCapabilitySelectorImpl implements GitLabTriageAndRemediationCapabilitySelector {

    private final Cursor cursor;

    GitLabTriageAndRemediationCapabilitySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public GitLabTriageAndRemediationFlowStatus flowStatus() {
        return cursor.requiredScalar(
                "flowStatus",
                LeafType.ofEnum(
                        GitLabTriageAndRemediationFlowStatus::of, GitLabTriageAndRemediationFlowStatus.AVAILABLE));
    }

    @Override
    public @Nullable GitLabSecurityScanProfileRunMode runMode() {
        return cursor.scalar(
                "runMode",
                LeafType.ofEnum(GitLabSecurityScanProfileRunMode::of, GitLabSecurityScanProfileRunMode.MANUAL));
    }

    @Override
    public GitLabScanProfileTriggerType triggerType() {
        return cursor.requiredScalar(
                "triggerType",
                LeafType.ofEnum(
                        GitLabScanProfileTriggerType::of, GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE));
    }
}
