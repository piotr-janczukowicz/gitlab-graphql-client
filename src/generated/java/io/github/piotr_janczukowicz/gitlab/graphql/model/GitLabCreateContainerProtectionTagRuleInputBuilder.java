package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateContainerProtectionTagRuleInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String tagNamePattern;
    private GitLabContainerProtectionTagRuleAccessLevel minimumAccessLevelForDelete;
    private GitLabContainerProtectionTagRuleAccessLevel minimumAccessLevelForPush;

    private GitLabCreateContainerProtectionTagRuleInputBuilder() {}

    public static GitLabCreateContainerProtectionTagRuleInputBuilder builder() {
        return new GitLabCreateContainerProtectionTagRuleInputBuilder();
    }

    public static GitLabCreateContainerProtectionTagRuleInputBuilder builder(final GitLabCreateContainerProtectionTagRuleInput from) {
        return new GitLabCreateContainerProtectionTagRuleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .tagNamePattern(from.tagNamePattern())
                .minimumAccessLevelForDelete(from.minimumAccessLevelForDelete())
                .minimumAccessLevelForPush(from.minimumAccessLevelForPush());
    }

    public GitLabCreateContainerProtectionTagRuleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateContainerProtectionTagRuleInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCreateContainerProtectionTagRuleInputBuilder tagNamePattern(final String tagNamePattern) {
        this.tagNamePattern = tagNamePattern;
        return this;
    }

    public GitLabCreateContainerProtectionTagRuleInputBuilder minimumAccessLevelForDelete(final GitLabContainerProtectionTagRuleAccessLevel minimumAccessLevelForDelete) {
        this.minimumAccessLevelForDelete = minimumAccessLevelForDelete;
        return this;
    }

    public GitLabCreateContainerProtectionTagRuleInputBuilder minimumAccessLevelForPush(final GitLabContainerProtectionTagRuleAccessLevel minimumAccessLevelForPush) {
        this.minimumAccessLevelForPush = minimumAccessLevelForPush;
        return this;
    }

    public GitLabCreateContainerProtectionTagRuleInput build() {
        return new GitLabCreateContainerProtectionTagRuleInput(clientMutationId, projectPath, tagNamePattern, minimumAccessLevelForDelete, minimumAccessLevelForPush);
    }
}
