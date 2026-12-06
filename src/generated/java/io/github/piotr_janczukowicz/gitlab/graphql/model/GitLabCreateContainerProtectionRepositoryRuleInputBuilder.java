package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateContainerProtectionRepositoryRuleInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String repositoryPathPattern;
    private GitLabContainerProtectionRepositoryRuleAccessLevel minimumAccessLevelForDelete;
    private GitLabContainerProtectionRepositoryRuleAccessLevel minimumAccessLevelForPush;

    private GitLabCreateContainerProtectionRepositoryRuleInputBuilder() {}

    public static GitLabCreateContainerProtectionRepositoryRuleInputBuilder builder() {
        return new GitLabCreateContainerProtectionRepositoryRuleInputBuilder();
    }

    public static GitLabCreateContainerProtectionRepositoryRuleInputBuilder builder(final GitLabCreateContainerProtectionRepositoryRuleInput from) {
        return new GitLabCreateContainerProtectionRepositoryRuleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .repositoryPathPattern(from.repositoryPathPattern())
                .minimumAccessLevelForDelete(from.minimumAccessLevelForDelete())
                .minimumAccessLevelForPush(from.minimumAccessLevelForPush());
    }

    public GitLabCreateContainerProtectionRepositoryRuleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateContainerProtectionRepositoryRuleInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCreateContainerProtectionRepositoryRuleInputBuilder repositoryPathPattern(final String repositoryPathPattern) {
        this.repositoryPathPattern = repositoryPathPattern;
        return this;
    }

    public GitLabCreateContainerProtectionRepositoryRuleInputBuilder minimumAccessLevelForDelete(final GitLabContainerProtectionRepositoryRuleAccessLevel minimumAccessLevelForDelete) {
        this.minimumAccessLevelForDelete = minimumAccessLevelForDelete;
        return this;
    }

    public GitLabCreateContainerProtectionRepositoryRuleInputBuilder minimumAccessLevelForPush(final GitLabContainerProtectionRepositoryRuleAccessLevel minimumAccessLevelForPush) {
        this.minimumAccessLevelForPush = minimumAccessLevelForPush;
        return this;
    }

    public GitLabCreateContainerProtectionRepositoryRuleInput build() {
        return new GitLabCreateContainerProtectionRepositoryRuleInput(clientMutationId, projectPath, repositoryPathPattern, minimumAccessLevelForDelete, minimumAccessLevelForPush);
    }
}
