package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateTerraformStateProtectionRuleInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String stateName;
    private GitLabTerraformStateProtectionRuleAccessLevel minimumAccessLevelForWrite;
    private GitLabTerraformStateProtectionRuleAllowedFrom allowedFrom;

    private GitLabCreateTerraformStateProtectionRuleInputBuilder() {}

    public static GitLabCreateTerraformStateProtectionRuleInputBuilder builder() {
        return new GitLabCreateTerraformStateProtectionRuleInputBuilder();
    }

    public static GitLabCreateTerraformStateProtectionRuleInputBuilder builder(final GitLabCreateTerraformStateProtectionRuleInput from) {
        return new GitLabCreateTerraformStateProtectionRuleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .stateName(from.stateName())
                .minimumAccessLevelForWrite(from.minimumAccessLevelForWrite())
                .allowedFrom(from.allowedFrom());
    }

    public GitLabCreateTerraformStateProtectionRuleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateTerraformStateProtectionRuleInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCreateTerraformStateProtectionRuleInputBuilder stateName(final String stateName) {
        this.stateName = stateName;
        return this;
    }

    public GitLabCreateTerraformStateProtectionRuleInputBuilder minimumAccessLevelForWrite(final GitLabTerraformStateProtectionRuleAccessLevel minimumAccessLevelForWrite) {
        this.minimumAccessLevelForWrite = minimumAccessLevelForWrite;
        return this;
    }

    public GitLabCreateTerraformStateProtectionRuleInputBuilder allowedFrom(final GitLabTerraformStateProtectionRuleAllowedFrom allowedFrom) {
        this.allowedFrom = allowedFrom;
        return this;
    }

    public GitLabCreateTerraformStateProtectionRuleInput build() {
        return new GitLabCreateTerraformStateProtectionRuleInput(clientMutationId, projectPath, stateName, minimumAccessLevelForWrite, allowedFrom);
    }
}
