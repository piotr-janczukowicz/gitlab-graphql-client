package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDeletePackagesProtectionRuleInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabDeletePackagesProtectionRuleInputBuilder() {}

    public static GitLabDeletePackagesProtectionRuleInputBuilder builder() {
        return new GitLabDeletePackagesProtectionRuleInputBuilder();
    }

    public static GitLabDeletePackagesProtectionRuleInputBuilder builder(final GitLabDeletePackagesProtectionRuleInput from) {
        return new GitLabDeletePackagesProtectionRuleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDeletePackagesProtectionRuleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDeletePackagesProtectionRuleInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDeletePackagesProtectionRuleInput build() {
        return new GitLabDeletePackagesProtectionRuleInput(clientMutationId, id);
    }
}
