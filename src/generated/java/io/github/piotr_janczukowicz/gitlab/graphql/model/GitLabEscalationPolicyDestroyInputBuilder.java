package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEscalationPolicyDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabEscalationPolicyDestroyInputBuilder() {}

    public static GitLabEscalationPolicyDestroyInputBuilder builder() {
        return new GitLabEscalationPolicyDestroyInputBuilder();
    }

    public static GitLabEscalationPolicyDestroyInputBuilder builder(final GitLabEscalationPolicyDestroyInput from) {
        return new GitLabEscalationPolicyDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabEscalationPolicyDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabEscalationPolicyDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabEscalationPolicyDestroyInput build() {
        return new GitLabEscalationPolicyDestroyInput(clientMutationId, id);
    }
}
