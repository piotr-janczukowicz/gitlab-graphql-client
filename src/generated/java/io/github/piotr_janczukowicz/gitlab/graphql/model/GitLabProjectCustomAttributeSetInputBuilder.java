package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCustomAttributeSetInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String key;
    private String value;

    private GitLabProjectCustomAttributeSetInputBuilder() {}

    public static GitLabProjectCustomAttributeSetInputBuilder builder() {
        return new GitLabProjectCustomAttributeSetInputBuilder();
    }

    public static GitLabProjectCustomAttributeSetInputBuilder builder(final GitLabProjectCustomAttributeSetInput from) {
        return new GitLabProjectCustomAttributeSetInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .key(from.key())
                .value(from.value());
    }

    public GitLabProjectCustomAttributeSetInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectCustomAttributeSetInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabProjectCustomAttributeSetInputBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectCustomAttributeSetInputBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectCustomAttributeSetInput build() {
        return new GitLabProjectCustomAttributeSetInput(clientMutationId, projectPath, key, value);
    }
}
