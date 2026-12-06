package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDeleteTerraformStateProtectionRuleInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabDeleteTerraformStateProtectionRuleInputBuilder() {}

    public static GitLabDeleteTerraformStateProtectionRuleInputBuilder builder() {
        return new GitLabDeleteTerraformStateProtectionRuleInputBuilder();
    }

    public static GitLabDeleteTerraformStateProtectionRuleInputBuilder builder(final GitLabDeleteTerraformStateProtectionRuleInput from) {
        return new GitLabDeleteTerraformStateProtectionRuleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDeleteTerraformStateProtectionRuleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDeleteTerraformStateProtectionRuleInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDeleteTerraformStateProtectionRuleInput build() {
        return new GitLabDeleteTerraformStateProtectionRuleInput(clientMutationId, id);
    }
}
