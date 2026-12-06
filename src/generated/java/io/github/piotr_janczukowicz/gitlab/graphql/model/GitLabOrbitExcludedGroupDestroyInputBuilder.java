package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrbitExcludedGroupDestroyInputBuilder {

    private String clientMutationId;
    private String groupPath;

    private GitLabOrbitExcludedGroupDestroyInputBuilder() {}

    public static GitLabOrbitExcludedGroupDestroyInputBuilder builder() {
        return new GitLabOrbitExcludedGroupDestroyInputBuilder();
    }

    public static GitLabOrbitExcludedGroupDestroyInputBuilder builder(final GitLabOrbitExcludedGroupDestroyInput from) {
        return new GitLabOrbitExcludedGroupDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath());
    }

    public GitLabOrbitExcludedGroupDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOrbitExcludedGroupDestroyInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabOrbitExcludedGroupDestroyInput build() {
        return new GitLabOrbitExcludedGroupDestroyInput(clientMutationId, groupPath);
    }
}
