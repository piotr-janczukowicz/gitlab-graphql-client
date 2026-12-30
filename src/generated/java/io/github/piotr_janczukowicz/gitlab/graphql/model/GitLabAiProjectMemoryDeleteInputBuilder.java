package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiProjectMemoryDeleteInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String id;

    private GitLabAiProjectMemoryDeleteInputBuilder() {}

    public static GitLabAiProjectMemoryDeleteInputBuilder builder() {
        return new GitLabAiProjectMemoryDeleteInputBuilder();
    }

    public static GitLabAiProjectMemoryDeleteInputBuilder builder(final GitLabAiProjectMemoryDeleteInput from) {
        return new GitLabAiProjectMemoryDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .id(from.id());
    }

    public GitLabAiProjectMemoryDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiProjectMemoryDeleteInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabAiProjectMemoryDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiProjectMemoryDeleteInput build() {
        return new GitLabAiProjectMemoryDeleteInput(clientMutationId, projectPath, id);
    }
}
