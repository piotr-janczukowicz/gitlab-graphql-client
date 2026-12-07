package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkforceSyncCreateInputBuilder {

    private String clientMutationId;
    private String groupPath;

    private GitLabWorkforceSyncCreateInputBuilder() {}

    public static GitLabWorkforceSyncCreateInputBuilder builder() {
        return new GitLabWorkforceSyncCreateInputBuilder();
    }

    public static GitLabWorkforceSyncCreateInputBuilder builder(final GitLabWorkforceSyncCreateInput from) {
        return new GitLabWorkforceSyncCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath());
    }

    public GitLabWorkforceSyncCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkforceSyncCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabWorkforceSyncCreateInput build() {
        return new GitLabWorkforceSyncCreateInput(clientMutationId, groupPath);
    }
}
