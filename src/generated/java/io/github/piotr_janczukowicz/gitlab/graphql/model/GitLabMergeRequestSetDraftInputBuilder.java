package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestSetDraftInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private Boolean draft;

    private GitLabMergeRequestSetDraftInputBuilder() {}

    public static GitLabMergeRequestSetDraftInputBuilder builder() {
        return new GitLabMergeRequestSetDraftInputBuilder();
    }

    public static GitLabMergeRequestSetDraftInputBuilder builder(final GitLabMergeRequestSetDraftInput from) {
        return new GitLabMergeRequestSetDraftInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .draft(from.draft());
    }

    public GitLabMergeRequestSetDraftInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestSetDraftInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestSetDraftInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestSetDraftInputBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitLabMergeRequestSetDraftInput build() {
        return new GitLabMergeRequestSetDraftInput(clientMutationId, projectPath, iid, draft);
    }
}
