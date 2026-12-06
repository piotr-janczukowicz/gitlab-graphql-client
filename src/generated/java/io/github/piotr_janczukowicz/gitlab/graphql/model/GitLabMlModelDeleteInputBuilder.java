package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlModelDeleteInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String id;

    private GitLabMlModelDeleteInputBuilder() {}

    public static GitLabMlModelDeleteInputBuilder builder() {
        return new GitLabMlModelDeleteInputBuilder();
    }

    public static GitLabMlModelDeleteInputBuilder builder(final GitLabMlModelDeleteInput from) {
        return new GitLabMlModelDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .id(from.id());
    }

    public GitLabMlModelDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMlModelDeleteInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMlModelDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMlModelDeleteInput build() {
        return new GitLabMlModelDeleteInput(clientMutationId, projectPath, id);
    }
}
