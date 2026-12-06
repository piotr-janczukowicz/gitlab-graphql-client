package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDeleteContainerProtectionTagRuleInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabDeleteContainerProtectionTagRuleInputBuilder() {}

    public static GitLabDeleteContainerProtectionTagRuleInputBuilder builder() {
        return new GitLabDeleteContainerProtectionTagRuleInputBuilder();
    }

    public static GitLabDeleteContainerProtectionTagRuleInputBuilder builder(final GitLabDeleteContainerProtectionTagRuleInput from) {
        return new GitLabDeleteContainerProtectionTagRuleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDeleteContainerProtectionTagRuleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDeleteContainerProtectionTagRuleInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDeleteContainerProtectionTagRuleInput build() {
        return new GitLabDeleteContainerProtectionTagRuleInput(clientMutationId, id);
    }
}
