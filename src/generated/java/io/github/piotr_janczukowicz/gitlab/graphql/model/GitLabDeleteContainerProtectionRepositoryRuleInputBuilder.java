package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDeleteContainerProtectionRepositoryRuleInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabDeleteContainerProtectionRepositoryRuleInputBuilder() {}

    public static GitLabDeleteContainerProtectionRepositoryRuleInputBuilder builder() {
        return new GitLabDeleteContainerProtectionRepositoryRuleInputBuilder();
    }

    public static GitLabDeleteContainerProtectionRepositoryRuleInputBuilder builder(final GitLabDeleteContainerProtectionRepositoryRuleInput from) {
        return new GitLabDeleteContainerProtectionRepositoryRuleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDeleteContainerProtectionRepositoryRuleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDeleteContainerProtectionRepositoryRuleInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDeleteContainerProtectionRepositoryRuleInput build() {
        return new GitLabDeleteContainerProtectionRepositoryRuleInput(clientMutationId, id);
    }
}
