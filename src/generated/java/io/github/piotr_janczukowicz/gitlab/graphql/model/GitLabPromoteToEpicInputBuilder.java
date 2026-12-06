package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPromoteToEpicInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private String groupPath;

    private GitLabPromoteToEpicInputBuilder() {}

    public static GitLabPromoteToEpicInputBuilder builder() {
        return new GitLabPromoteToEpicInputBuilder();
    }

    public static GitLabPromoteToEpicInputBuilder builder(final GitLabPromoteToEpicInput from) {
        return new GitLabPromoteToEpicInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .groupPath(from.groupPath());
    }

    public GitLabPromoteToEpicInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPromoteToEpicInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabPromoteToEpicInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabPromoteToEpicInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabPromoteToEpicInput build() {
        return new GitLabPromoteToEpicInput(clientMutationId, projectPath, iid, groupPath);
    }
}
