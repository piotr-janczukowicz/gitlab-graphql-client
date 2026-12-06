package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabProjectComplianceViolationFilterInputBuilder {

    private String projectId;
    private String controlId;
    private List<GitLabComplianceViolationStatus> status;
    private LocalDate createdBefore;
    private LocalDate createdAfter;

    private GitLabProjectComplianceViolationFilterInputBuilder() {}

    public static GitLabProjectComplianceViolationFilterInputBuilder builder() {
        return new GitLabProjectComplianceViolationFilterInputBuilder();
    }

    public static GitLabProjectComplianceViolationFilterInputBuilder builder(final GitLabProjectComplianceViolationFilterInput from) {
        return new GitLabProjectComplianceViolationFilterInputBuilder()
                .projectId(from.projectId())
                .controlId(from.controlId())
                .status(from.status())
                .createdBefore(from.createdBefore())
                .createdAfter(from.createdAfter());
    }

    public GitLabProjectComplianceViolationFilterInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabProjectComplianceViolationFilterInputBuilder controlId(final String controlId) {
        this.controlId = controlId;
        return this;
    }

    public GitLabProjectComplianceViolationFilterInputBuilder status(final List<GitLabComplianceViolationStatus> status) {
        this.status = status;
        return this;
    }

    public GitLabProjectComplianceViolationFilterInputBuilder createdBefore(final LocalDate createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabProjectComplianceViolationFilterInputBuilder createdAfter(final LocalDate createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabProjectComplianceViolationFilterInput build() {
        return new GitLabProjectComplianceViolationFilterInput(projectId, controlId, status, createdBefore, createdAfter);
    }
}
