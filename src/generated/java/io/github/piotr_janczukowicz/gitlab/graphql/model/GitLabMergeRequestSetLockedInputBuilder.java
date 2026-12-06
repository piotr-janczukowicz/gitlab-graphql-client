package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestSetLockedInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private Boolean locked;

    private GitLabMergeRequestSetLockedInputBuilder() {}

    public static GitLabMergeRequestSetLockedInputBuilder builder() {
        return new GitLabMergeRequestSetLockedInputBuilder();
    }

    public static GitLabMergeRequestSetLockedInputBuilder builder(final GitLabMergeRequestSetLockedInput from) {
        return new GitLabMergeRequestSetLockedInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .locked(from.locked());
    }

    public GitLabMergeRequestSetLockedInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestSetLockedInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestSetLockedInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestSetLockedInputBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabMergeRequestSetLockedInput build() {
        return new GitLabMergeRequestSetLockedInput(clientMutationId, projectPath, iid, locked);
    }
}
