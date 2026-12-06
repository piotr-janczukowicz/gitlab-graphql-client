package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoWorkflowToolAccessPoliciesFilterBuilder {

    private String projectId;

    private GitLabDuoWorkflowToolAccessPoliciesFilterBuilder() {}

    public static GitLabDuoWorkflowToolAccessPoliciesFilterBuilder builder() {
        return new GitLabDuoWorkflowToolAccessPoliciesFilterBuilder();
    }

    public static GitLabDuoWorkflowToolAccessPoliciesFilterBuilder builder(final GitLabDuoWorkflowToolAccessPoliciesFilter from) {
        return new GitLabDuoWorkflowToolAccessPoliciesFilterBuilder()
                .projectId(from.projectId());
    }

    public GitLabDuoWorkflowToolAccessPoliciesFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabDuoWorkflowToolAccessPoliciesFilter build() {
        return new GitLabDuoWorkflowToolAccessPoliciesFilter(projectId);
    }
}
