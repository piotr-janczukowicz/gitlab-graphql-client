package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateRequirementInputBuilder {

    private String clientMutationId;
    private String title;
    private String description;
    private String projectPath;
    private GitLabRequirementState state;
    private String iid;
    private String workItemIid;
    private GitLabTestReportState lastTestReportState;

    private GitLabUpdateRequirementInputBuilder() {}

    public static GitLabUpdateRequirementInputBuilder builder() {
        return new GitLabUpdateRequirementInputBuilder();
    }

    public static GitLabUpdateRequirementInputBuilder builder(final GitLabUpdateRequirementInput from) {
        return new GitLabUpdateRequirementInputBuilder()
                .clientMutationId(from.clientMutationId())
                .title(from.title())
                .description(from.description())
                .projectPath(from.projectPath())
                .state(from.state())
                .iid(from.iid())
                .workItemIid(from.workItemIid())
                .lastTestReportState(from.lastTestReportState());
    }

    public GitLabUpdateRequirementInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateRequirementInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabUpdateRequirementInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabUpdateRequirementInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabUpdateRequirementInputBuilder state(final GitLabRequirementState state) {
        this.state = state;
        return this;
    }

    public GitLabUpdateRequirementInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabUpdateRequirementInputBuilder workItemIid(final String workItemIid) {
        this.workItemIid = workItemIid;
        return this;
    }

    public GitLabUpdateRequirementInputBuilder lastTestReportState(final GitLabTestReportState lastTestReportState) {
        this.lastTestReportState = lastTestReportState;
        return this;
    }

    public GitLabUpdateRequirementInput build() {
        return new GitLabUpdateRequirementInput(clientMutationId, title, description, projectPath, state, iid, workItemIid, lastTestReportState);
    }
}
