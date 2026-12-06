package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCdRolloutGateResolveInputBuilder {

    private String clientMutationId;
    private String id;
    private GitLabCdRolloutGateStatus status;
    private String resolutionReason;

    private GitLabCdRolloutGateResolveInputBuilder() {}

    public static GitLabCdRolloutGateResolveInputBuilder builder() {
        return new GitLabCdRolloutGateResolveInputBuilder();
    }

    public static GitLabCdRolloutGateResolveInputBuilder builder(final GitLabCdRolloutGateResolveInput from) {
        return new GitLabCdRolloutGateResolveInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .status(from.status())
                .resolutionReason(from.resolutionReason());
    }

    public GitLabCdRolloutGateResolveInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCdRolloutGateResolveInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabCdRolloutGateResolveInputBuilder status(final GitLabCdRolloutGateStatus status) {
        this.status = status;
        return this;
    }

    public GitLabCdRolloutGateResolveInputBuilder resolutionReason(final String resolutionReason) {
        this.resolutionReason = resolutionReason;
        return this;
    }

    public GitLabCdRolloutGateResolveInput build() {
        return new GitLabCdRolloutGateResolveInput(clientMutationId, id, status, resolutionReason);
    }
}
