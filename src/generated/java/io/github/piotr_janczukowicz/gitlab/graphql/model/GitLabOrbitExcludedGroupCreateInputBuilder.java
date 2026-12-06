package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrbitExcludedGroupCreateInputBuilder {

    private String clientMutationId;
    private String groupPath;

    private GitLabOrbitExcludedGroupCreateInputBuilder() {}

    public static GitLabOrbitExcludedGroupCreateInputBuilder builder() {
        return new GitLabOrbitExcludedGroupCreateInputBuilder();
    }

    public static GitLabOrbitExcludedGroupCreateInputBuilder builder(final GitLabOrbitExcludedGroupCreateInput from) {
        return new GitLabOrbitExcludedGroupCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath());
    }

    public GitLabOrbitExcludedGroupCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOrbitExcludedGroupCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabOrbitExcludedGroupCreateInput build() {
        return new GitLabOrbitExcludedGroupCreateInput(clientMutationId, groupPath);
    }
}
