package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlModelDestroyInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String id;

    private GitLabMlModelDestroyInputBuilder() {}

    public static GitLabMlModelDestroyInputBuilder builder() {
        return new GitLabMlModelDestroyInputBuilder();
    }

    public static GitLabMlModelDestroyInputBuilder builder(final GitLabMlModelDestroyInput from) {
        return new GitLabMlModelDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .id(from.id());
    }

    public GitLabMlModelDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMlModelDestroyInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMlModelDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMlModelDestroyInput build() {
        return new GitLabMlModelDestroyInput(clientMutationId, projectPath, id);
    }
}
