package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRefreshFindingTokenStatusInputBuilder {

    private String clientMutationId;
    private String vulnerabilityId;

    private GitLabRefreshFindingTokenStatusInputBuilder() {}

    public static GitLabRefreshFindingTokenStatusInputBuilder builder() {
        return new GitLabRefreshFindingTokenStatusInputBuilder();
    }

    public static GitLabRefreshFindingTokenStatusInputBuilder builder(final GitLabRefreshFindingTokenStatusInput from) {
        return new GitLabRefreshFindingTokenStatusInputBuilder()
                .clientMutationId(from.clientMutationId())
                .vulnerabilityId(from.vulnerabilityId());
    }

    public GitLabRefreshFindingTokenStatusInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabRefreshFindingTokenStatusInputBuilder vulnerabilityId(final String vulnerabilityId) {
        this.vulnerabilityId = vulnerabilityId;
        return this;
    }

    public GitLabRefreshFindingTokenStatusInput build() {
        return new GitLabRefreshFindingTokenStatusInput(clientMutationId, vulnerabilityId);
    }
}
