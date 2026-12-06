package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestCreateWorkItemRelationsInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private List<String> workItemIds;
    private GitLabMergeRequestWorkItemLinkType linkType;

    private GitLabMergeRequestCreateWorkItemRelationsInputBuilder() {}

    public static GitLabMergeRequestCreateWorkItemRelationsInputBuilder builder() {
        return new GitLabMergeRequestCreateWorkItemRelationsInputBuilder();
    }

    public static GitLabMergeRequestCreateWorkItemRelationsInputBuilder builder(final GitLabMergeRequestCreateWorkItemRelationsInput from) {
        return new GitLabMergeRequestCreateWorkItemRelationsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .workItemIds(from.workItemIds())
                .linkType(from.linkType());
    }

    public GitLabMergeRequestCreateWorkItemRelationsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestCreateWorkItemRelationsInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestCreateWorkItemRelationsInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestCreateWorkItemRelationsInputBuilder workItemIds(final List<String> workItemIds) {
        this.workItemIds = workItemIds;
        return this;
    }

    public GitLabMergeRequestCreateWorkItemRelationsInputBuilder linkType(final GitLabMergeRequestWorkItemLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabMergeRequestCreateWorkItemRelationsInput build() {
        return new GitLabMergeRequestCreateWorkItemRelationsInput(clientMutationId, projectPath, iid, workItemIds, linkType);
    }
}
