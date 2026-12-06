package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserCalloutDeleteInputBuilder {

    private String clientMutationId;
    private String featureName;

    private GitLabUserCalloutDeleteInputBuilder() {}

    public static GitLabUserCalloutDeleteInputBuilder builder() {
        return new GitLabUserCalloutDeleteInputBuilder();
    }

    public static GitLabUserCalloutDeleteInputBuilder builder(final GitLabUserCalloutDeleteInput from) {
        return new GitLabUserCalloutDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .featureName(from.featureName());
    }

    public GitLabUserCalloutDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUserCalloutDeleteInputBuilder featureName(final String featureName) {
        this.featureName = featureName;
        return this;
    }

    public GitLabUserCalloutDeleteInput build() {
        return new GitLabUserCalloutDeleteInput(clientMutationId, featureName);
    }
}
