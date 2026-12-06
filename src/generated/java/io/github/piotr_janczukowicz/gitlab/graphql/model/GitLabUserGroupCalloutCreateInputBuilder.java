package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserGroupCalloutCreateInputBuilder {

    private String clientMutationId;
    private String featureName;
    private String groupId;

    private GitLabUserGroupCalloutCreateInputBuilder() {}

    public static GitLabUserGroupCalloutCreateInputBuilder builder() {
        return new GitLabUserGroupCalloutCreateInputBuilder();
    }

    public static GitLabUserGroupCalloutCreateInputBuilder builder(final GitLabUserGroupCalloutCreateInput from) {
        return new GitLabUserGroupCalloutCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .featureName(from.featureName())
                .groupId(from.groupId());
    }

    public GitLabUserGroupCalloutCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUserGroupCalloutCreateInputBuilder featureName(final String featureName) {
        this.featureName = featureName;
        return this;
    }

    public GitLabUserGroupCalloutCreateInputBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabUserGroupCalloutCreateInput build() {
        return new GitLabUserGroupCalloutCreateInput(clientMutationId, featureName, groupId);
    }
}
