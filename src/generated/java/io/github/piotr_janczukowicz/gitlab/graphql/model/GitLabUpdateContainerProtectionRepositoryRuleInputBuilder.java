package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabUpdateContainerProtectionRepositoryRuleInputBuilder {

    private String clientMutationId;
    private String id;
    private String repositoryPathPattern;
    private OptionalNull<GitLabContainerProtectionRepositoryRuleAccessLevel> minimumAccessLevelForDelete;
    private OptionalNull<GitLabContainerProtectionRepositoryRuleAccessLevel> minimumAccessLevelForPush;

    private GitLabUpdateContainerProtectionRepositoryRuleInputBuilder() {}

    public static GitLabUpdateContainerProtectionRepositoryRuleInputBuilder builder() {
        return new GitLabUpdateContainerProtectionRepositoryRuleInputBuilder();
    }

    public static GitLabUpdateContainerProtectionRepositoryRuleInputBuilder builder(final GitLabUpdateContainerProtectionRepositoryRuleInput from) {
        return new GitLabUpdateContainerProtectionRepositoryRuleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .repositoryPathPattern(from.repositoryPathPattern())
                .minimumAccessLevelForDelete(from.minimumAccessLevelForDelete())
                .minimumAccessLevelForPush(from.minimumAccessLevelForPush());
    }

    public GitLabUpdateContainerProtectionRepositoryRuleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateContainerProtectionRepositoryRuleInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabUpdateContainerProtectionRepositoryRuleInputBuilder repositoryPathPattern(final String repositoryPathPattern) {
        this.repositoryPathPattern = repositoryPathPattern;
        return this;
    }

    public GitLabUpdateContainerProtectionRepositoryRuleInputBuilder minimumAccessLevelForDelete(final OptionalNull<GitLabContainerProtectionRepositoryRuleAccessLevel> minimumAccessLevelForDelete) {
        this.minimumAccessLevelForDelete = minimumAccessLevelForDelete;
        return this;
    }

    public GitLabUpdateContainerProtectionRepositoryRuleInputBuilder minimumAccessLevelForPush(final OptionalNull<GitLabContainerProtectionRepositoryRuleAccessLevel> minimumAccessLevelForPush) {
        this.minimumAccessLevelForPush = minimumAccessLevelForPush;
        return this;
    }

    public GitLabUpdateContainerProtectionRepositoryRuleInput build() {
        return new GitLabUpdateContainerProtectionRepositoryRuleInput(clientMutationId, id, repositoryPathPattern, minimumAccessLevelForDelete, minimumAccessLevelForPush);
    }
}
