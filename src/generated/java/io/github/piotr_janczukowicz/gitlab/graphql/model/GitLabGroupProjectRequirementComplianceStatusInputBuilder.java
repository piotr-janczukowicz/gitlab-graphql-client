package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupProjectRequirementComplianceStatusInputBuilder {

    private String requirementId;
    private String frameworkId;
    private String projectId;

    private GitLabGroupProjectRequirementComplianceStatusInputBuilder() {}

    public static GitLabGroupProjectRequirementComplianceStatusInputBuilder builder() {
        return new GitLabGroupProjectRequirementComplianceStatusInputBuilder();
    }

    public static GitLabGroupProjectRequirementComplianceStatusInputBuilder builder(final GitLabGroupProjectRequirementComplianceStatusInput from) {
        return new GitLabGroupProjectRequirementComplianceStatusInputBuilder()
                .requirementId(from.requirementId())
                .frameworkId(from.frameworkId())
                .projectId(from.projectId());
    }

    public GitLabGroupProjectRequirementComplianceStatusInputBuilder requirementId(final String requirementId) {
        this.requirementId = requirementId;
        return this;
    }

    public GitLabGroupProjectRequirementComplianceStatusInputBuilder frameworkId(final String frameworkId) {
        this.frameworkId = frameworkId;
        return this;
    }

    public GitLabGroupProjectRequirementComplianceStatusInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabGroupProjectRequirementComplianceStatusInput build() {
        return new GitLabGroupProjectRequirementComplianceStatusInput(requirementId, frameworkId, projectId);
    }
}
