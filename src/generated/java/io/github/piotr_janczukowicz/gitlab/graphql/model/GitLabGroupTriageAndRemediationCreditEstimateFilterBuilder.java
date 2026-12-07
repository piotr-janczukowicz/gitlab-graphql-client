package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupTriageAndRemediationCreditEstimateFilterBuilder {

    private List<String> projectIds;

    private GitLabGroupTriageAndRemediationCreditEstimateFilterBuilder() {}

    public static GitLabGroupTriageAndRemediationCreditEstimateFilterBuilder builder() {
        return new GitLabGroupTriageAndRemediationCreditEstimateFilterBuilder();
    }

    public static GitLabGroupTriageAndRemediationCreditEstimateFilterBuilder builder(final GitLabGroupTriageAndRemediationCreditEstimateFilter from) {
        return new GitLabGroupTriageAndRemediationCreditEstimateFilterBuilder()
                .projectIds(from.projectIds());
    }

    public GitLabGroupTriageAndRemediationCreditEstimateFilterBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabGroupTriageAndRemediationCreditEstimateFilter build() {
        return new GitLabGroupTriageAndRemediationCreditEstimateFilter(projectIds);
    }
}
