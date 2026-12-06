package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserCustomAttributeSetInputBuilder {

    private String clientMutationId;
    private String userId;
    private String key;
    private String value;

    private GitLabUserCustomAttributeSetInputBuilder() {}

    public static GitLabUserCustomAttributeSetInputBuilder builder() {
        return new GitLabUserCustomAttributeSetInputBuilder();
    }

    public static GitLabUserCustomAttributeSetInputBuilder builder(final GitLabUserCustomAttributeSetInput from) {
        return new GitLabUserCustomAttributeSetInputBuilder()
                .clientMutationId(from.clientMutationId())
                .userId(from.userId())
                .key(from.key())
                .value(from.value());
    }

    public GitLabUserCustomAttributeSetInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUserCustomAttributeSetInputBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabUserCustomAttributeSetInputBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabUserCustomAttributeSetInputBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabUserCustomAttributeSetInput build() {
        return new GitLabUserCustomAttributeSetInput(clientMutationId, userId, key, value);
    }
}
