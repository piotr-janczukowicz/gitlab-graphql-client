package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateBranchInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String name;
    private String ref;

    private GitLabCreateBranchInputBuilder() {}

    public static GitLabCreateBranchInputBuilder builder() {
        return new GitLabCreateBranchInputBuilder();
    }

    public static GitLabCreateBranchInputBuilder builder(final GitLabCreateBranchInput from) {
        return new GitLabCreateBranchInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .name(from.name())
                .ref(from.ref());
    }

    public GitLabCreateBranchInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateBranchInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCreateBranchInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCreateBranchInputBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabCreateBranchInput build() {
        return new GitLabCreateBranchInput(clientMutationId, projectPath, name, ref);
    }
}
