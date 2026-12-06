package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrbitStartTrialInputBuilder {

    private String clientMutationId;
    private String groupPath;

    private GitLabOrbitStartTrialInputBuilder() {}

    public static GitLabOrbitStartTrialInputBuilder builder() {
        return new GitLabOrbitStartTrialInputBuilder();
    }

    public static GitLabOrbitStartTrialInputBuilder builder(final GitLabOrbitStartTrialInput from) {
        return new GitLabOrbitStartTrialInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath());
    }

    public GitLabOrbitStartTrialInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOrbitStartTrialInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabOrbitStartTrialInput build() {
        return new GitLabOrbitStartTrialInput(clientMutationId, groupPath);
    }
}
