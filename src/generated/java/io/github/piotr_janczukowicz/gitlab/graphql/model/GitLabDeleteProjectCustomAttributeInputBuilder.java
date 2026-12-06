package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDeleteProjectCustomAttributeInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String key;

    private GitLabDeleteProjectCustomAttributeInputBuilder() {}

    public static GitLabDeleteProjectCustomAttributeInputBuilder builder() {
        return new GitLabDeleteProjectCustomAttributeInputBuilder();
    }

    public static GitLabDeleteProjectCustomAttributeInputBuilder builder(final GitLabDeleteProjectCustomAttributeInput from) {
        return new GitLabDeleteProjectCustomAttributeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .key(from.key());
    }

    public GitLabDeleteProjectCustomAttributeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDeleteProjectCustomAttributeInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabDeleteProjectCustomAttributeInputBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabDeleteProjectCustomAttributeInput build() {
        return new GitLabDeleteProjectCustomAttributeInput(clientMutationId, projectPath, key);
    }
}
