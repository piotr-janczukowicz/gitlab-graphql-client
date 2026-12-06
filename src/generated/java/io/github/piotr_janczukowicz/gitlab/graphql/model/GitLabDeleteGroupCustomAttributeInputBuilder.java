package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDeleteGroupCustomAttributeInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private String key;

    private GitLabDeleteGroupCustomAttributeInputBuilder() {}

    public static GitLabDeleteGroupCustomAttributeInputBuilder builder() {
        return new GitLabDeleteGroupCustomAttributeInputBuilder();
    }

    public static GitLabDeleteGroupCustomAttributeInputBuilder builder(final GitLabDeleteGroupCustomAttributeInput from) {
        return new GitLabDeleteGroupCustomAttributeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .key(from.key());
    }

    public GitLabDeleteGroupCustomAttributeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDeleteGroupCustomAttributeInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabDeleteGroupCustomAttributeInputBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabDeleteGroupCustomAttributeInput build() {
        return new GitLabDeleteGroupCustomAttributeInput(clientMutationId, groupPath, key);
    }
}
