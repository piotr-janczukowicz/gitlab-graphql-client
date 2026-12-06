package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabComplianceViolationInputBuilder {

    private LocalDate mergedBefore;
    private LocalDate mergedAfter;
    private String targetBranch;
    private List<String> projectIds;

    private GitLabComplianceViolationInputBuilder() {}

    public static GitLabComplianceViolationInputBuilder builder() {
        return new GitLabComplianceViolationInputBuilder();
    }

    public static GitLabComplianceViolationInputBuilder builder(final GitLabComplianceViolationInput from) {
        return new GitLabComplianceViolationInputBuilder()
                .mergedBefore(from.mergedBefore())
                .mergedAfter(from.mergedAfter())
                .targetBranch(from.targetBranch())
                .projectIds(from.projectIds());
    }

    public GitLabComplianceViolationInputBuilder mergedBefore(final LocalDate mergedBefore) {
        this.mergedBefore = mergedBefore;
        return this;
    }

    public GitLabComplianceViolationInputBuilder mergedAfter(final LocalDate mergedAfter) {
        this.mergedAfter = mergedAfter;
        return this;
    }

    public GitLabComplianceViolationInputBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabComplianceViolationInputBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabComplianceViolationInput build() {
        return new GitLabComplianceViolationInput(mergedBefore, mergedAfter, targetBranch, projectIds);
    }
}
