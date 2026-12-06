package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestDestroyWorkItemRelationsInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private List<String> ids;

    private GitLabMergeRequestDestroyWorkItemRelationsInputBuilder() {}

    public static GitLabMergeRequestDestroyWorkItemRelationsInputBuilder builder() {
        return new GitLabMergeRequestDestroyWorkItemRelationsInputBuilder();
    }

    public static GitLabMergeRequestDestroyWorkItemRelationsInputBuilder builder(final GitLabMergeRequestDestroyWorkItemRelationsInput from) {
        return new GitLabMergeRequestDestroyWorkItemRelationsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .ids(from.ids());
    }

    public GitLabMergeRequestDestroyWorkItemRelationsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestDestroyWorkItemRelationsInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestDestroyWorkItemRelationsInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestDestroyWorkItemRelationsInputBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabMergeRequestDestroyWorkItemRelationsInput build() {
        return new GitLabMergeRequestDestroyWorkItemRelationsInput(clientMutationId, projectPath, iid, ids);
    }
}
