package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupTriageAndRemediationCoverageCountersFilterBuilder {

    private GitLabScanProfileTriggerType triggerType;

    private GitLabGroupTriageAndRemediationCoverageCountersFilterBuilder() {}

    public static GitLabGroupTriageAndRemediationCoverageCountersFilterBuilder builder() {
        return new GitLabGroupTriageAndRemediationCoverageCountersFilterBuilder();
    }

    public static GitLabGroupTriageAndRemediationCoverageCountersFilterBuilder builder(final GitLabGroupTriageAndRemediationCoverageCountersFilter from) {
        return new GitLabGroupTriageAndRemediationCoverageCountersFilterBuilder()
                .triggerType(from.triggerType());
    }

    public GitLabGroupTriageAndRemediationCoverageCountersFilterBuilder triggerType(final GitLabScanProfileTriggerType triggerType) {
        this.triggerType = triggerType;
        return this;
    }

    public GitLabGroupTriageAndRemediationCoverageCountersFilter build() {
        return new GitLabGroupTriageAndRemediationCoverageCountersFilter(triggerType);
    }
}
