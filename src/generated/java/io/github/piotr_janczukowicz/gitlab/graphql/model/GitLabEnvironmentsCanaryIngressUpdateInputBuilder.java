package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEnvironmentsCanaryIngressUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private Integer weight;

    private GitLabEnvironmentsCanaryIngressUpdateInputBuilder() {}

    public static GitLabEnvironmentsCanaryIngressUpdateInputBuilder builder() {
        return new GitLabEnvironmentsCanaryIngressUpdateInputBuilder();
    }

    public static GitLabEnvironmentsCanaryIngressUpdateInputBuilder builder(final GitLabEnvironmentsCanaryIngressUpdateInput from) {
        return new GitLabEnvironmentsCanaryIngressUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .weight(from.weight());
    }

    public GitLabEnvironmentsCanaryIngressUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabEnvironmentsCanaryIngressUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabEnvironmentsCanaryIngressUpdateInputBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabEnvironmentsCanaryIngressUpdateInput build() {
        return new GitLabEnvironmentsCanaryIngressUpdateInput(clientMutationId, id, weight);
    }
}
