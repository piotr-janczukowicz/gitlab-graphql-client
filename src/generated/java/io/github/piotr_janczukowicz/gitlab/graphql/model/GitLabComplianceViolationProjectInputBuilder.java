package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabComplianceViolationProjectInputBuilder {

    private LocalDate mergedBefore;
    private LocalDate mergedAfter;
    private String targetBranch;

    private GitLabComplianceViolationProjectInputBuilder() {}

    public static GitLabComplianceViolationProjectInputBuilder builder() {
        return new GitLabComplianceViolationProjectInputBuilder();
    }

    public static GitLabComplianceViolationProjectInputBuilder builder(final GitLabComplianceViolationProjectInput from) {
        return new GitLabComplianceViolationProjectInputBuilder()
                .mergedBefore(from.mergedBefore())
                .mergedAfter(from.mergedAfter())
                .targetBranch(from.targetBranch());
    }

    public GitLabComplianceViolationProjectInputBuilder mergedBefore(final LocalDate mergedBefore) {
        this.mergedBefore = mergedBefore;
        return this;
    }

    public GitLabComplianceViolationProjectInputBuilder mergedAfter(final LocalDate mergedAfter) {
        this.mergedAfter = mergedAfter;
        return this;
    }

    public GitLabComplianceViolationProjectInputBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabComplianceViolationProjectInput build() {
        return new GitLabComplianceViolationProjectInput(mergedBefore, mergedAfter, targetBranch);
    }
}
