package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestSetMilestoneInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private String milestoneId;

    private GitLabMergeRequestSetMilestoneInputBuilder() {}

    public static GitLabMergeRequestSetMilestoneInputBuilder builder() {
        return new GitLabMergeRequestSetMilestoneInputBuilder();
    }

    public static GitLabMergeRequestSetMilestoneInputBuilder builder(final GitLabMergeRequestSetMilestoneInput from) {
        return new GitLabMergeRequestSetMilestoneInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .milestoneId(from.milestoneId());
    }

    public GitLabMergeRequestSetMilestoneInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestSetMilestoneInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestSetMilestoneInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestSetMilestoneInputBuilder milestoneId(final String milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabMergeRequestSetMilestoneInput build() {
        return new GitLabMergeRequestSetMilestoneInput(clientMutationId, projectPath, iid, milestoneId);
    }
}
