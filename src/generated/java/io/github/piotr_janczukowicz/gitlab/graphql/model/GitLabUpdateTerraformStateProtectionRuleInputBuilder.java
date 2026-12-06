package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateTerraformStateProtectionRuleInputBuilder {

    private String clientMutationId;
    private String id;
    private String stateName;
    private GitLabTerraformStateProtectionRuleAccessLevel minimumAccessLevelForWrite;
    private GitLabTerraformStateProtectionRuleAllowedFrom allowedFrom;

    private GitLabUpdateTerraformStateProtectionRuleInputBuilder() {}

    public static GitLabUpdateTerraformStateProtectionRuleInputBuilder builder() {
        return new GitLabUpdateTerraformStateProtectionRuleInputBuilder();
    }

    public static GitLabUpdateTerraformStateProtectionRuleInputBuilder builder(final GitLabUpdateTerraformStateProtectionRuleInput from) {
        return new GitLabUpdateTerraformStateProtectionRuleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .stateName(from.stateName())
                .minimumAccessLevelForWrite(from.minimumAccessLevelForWrite())
                .allowedFrom(from.allowedFrom());
    }

    public GitLabUpdateTerraformStateProtectionRuleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateTerraformStateProtectionRuleInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabUpdateTerraformStateProtectionRuleInputBuilder stateName(final String stateName) {
        this.stateName = stateName;
        return this;
    }

    public GitLabUpdateTerraformStateProtectionRuleInputBuilder minimumAccessLevelForWrite(final GitLabTerraformStateProtectionRuleAccessLevel minimumAccessLevelForWrite) {
        this.minimumAccessLevelForWrite = minimumAccessLevelForWrite;
        return this;
    }

    public GitLabUpdateTerraformStateProtectionRuleInputBuilder allowedFrom(final GitLabTerraformStateProtectionRuleAllowedFrom allowedFrom) {
        this.allowedFrom = allowedFrom;
        return this;
    }

    public GitLabUpdateTerraformStateProtectionRuleInput build() {
        return new GitLabUpdateTerraformStateProtectionRuleInput(clientMutationId, id, stateName, minimumAccessLevelForWrite, allowedFrom);
    }
}
