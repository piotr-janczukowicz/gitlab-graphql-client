package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSetGroupCustomAttributeInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private String key;
    private String value;

    private GitLabSetGroupCustomAttributeInputBuilder() {}

    public static GitLabSetGroupCustomAttributeInputBuilder builder() {
        return new GitLabSetGroupCustomAttributeInputBuilder();
    }

    public static GitLabSetGroupCustomAttributeInputBuilder builder(final GitLabSetGroupCustomAttributeInput from) {
        return new GitLabSetGroupCustomAttributeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .key(from.key())
                .value(from.value());
    }

    public GitLabSetGroupCustomAttributeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSetGroupCustomAttributeInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabSetGroupCustomAttributeInputBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabSetGroupCustomAttributeInputBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabSetGroupCustomAttributeInput build() {
        return new GitLabSetGroupCustomAttributeInput(clientMutationId, groupPath, key, value);
    }
}
