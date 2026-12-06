package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserCalloutCreateInputBuilder {

    private String clientMutationId;
    private String featureName;

    private GitLabUserCalloutCreateInputBuilder() {}

    public static GitLabUserCalloutCreateInputBuilder builder() {
        return new GitLabUserCalloutCreateInputBuilder();
    }

    public static GitLabUserCalloutCreateInputBuilder builder(final GitLabUserCalloutCreateInput from) {
        return new GitLabUserCalloutCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .featureName(from.featureName());
    }

    public GitLabUserCalloutCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUserCalloutCreateInputBuilder featureName(final String featureName) {
        this.featureName = featureName;
        return this;
    }

    public GitLabUserCalloutCreateInput build() {
        return new GitLabUserCalloutCreateInput(clientMutationId, featureName);
    }
}
