package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoWorkflowToolAccessPolicyFilterBuilder {

    private String projectId;

    private GitLabDuoWorkflowToolAccessPolicyFilterBuilder() {}

    public static GitLabDuoWorkflowToolAccessPolicyFilterBuilder builder() {
        return new GitLabDuoWorkflowToolAccessPolicyFilterBuilder();
    }

    public static GitLabDuoWorkflowToolAccessPolicyFilterBuilder builder(final GitLabDuoWorkflowToolAccessPolicyFilter from) {
        return new GitLabDuoWorkflowToolAccessPolicyFilterBuilder()
                .projectId(from.projectId());
    }

    public GitLabDuoWorkflowToolAccessPolicyFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabDuoWorkflowToolAccessPolicyFilter build() {
        return new GitLabDuoWorkflowToolAccessPolicyFilter(projectId);
    }
}
