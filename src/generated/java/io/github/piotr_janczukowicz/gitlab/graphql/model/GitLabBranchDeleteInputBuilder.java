package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBranchDeleteInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String name;

    private GitLabBranchDeleteInputBuilder() {}

    public static GitLabBranchDeleteInputBuilder builder() {
        return new GitLabBranchDeleteInputBuilder();
    }

    public static GitLabBranchDeleteInputBuilder builder(final GitLabBranchDeleteInput from) {
        return new GitLabBranchDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .name(from.name());
    }

    public GitLabBranchDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabBranchDeleteInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabBranchDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabBranchDeleteInput build() {
        return new GitLabBranchDeleteInput(clientMutationId, projectPath, name);
    }
}
