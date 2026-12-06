package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDeleteUserCustomAttributeInputBuilder {

    private String clientMutationId;
    private String userId;
    private String key;

    private GitLabDeleteUserCustomAttributeInputBuilder() {}

    public static GitLabDeleteUserCustomAttributeInputBuilder builder() {
        return new GitLabDeleteUserCustomAttributeInputBuilder();
    }

    public static GitLabDeleteUserCustomAttributeInputBuilder builder(final GitLabDeleteUserCustomAttributeInput from) {
        return new GitLabDeleteUserCustomAttributeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .userId(from.userId())
                .key(from.key());
    }

    public GitLabDeleteUserCustomAttributeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDeleteUserCustomAttributeInputBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabDeleteUserCustomAttributeInputBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabDeleteUserCustomAttributeInput build() {
        return new GitLabDeleteUserCustomAttributeInput(clientMutationId, userId, key);
    }
}
