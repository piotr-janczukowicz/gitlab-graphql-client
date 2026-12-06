package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreatePackagesProtectionRuleInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String packageNamePattern;
    private GitLabPackagesProtectionRulePackageType packageType;
    private GitLabPackagesProtectionRuleAccessLevelForDelete minimumAccessLevelForDelete;
    private GitLabPackagesProtectionRuleAccessLevel minimumAccessLevelForPush;

    private GitLabCreatePackagesProtectionRuleInputBuilder() {}

    public static GitLabCreatePackagesProtectionRuleInputBuilder builder() {
        return new GitLabCreatePackagesProtectionRuleInputBuilder();
    }

    public static GitLabCreatePackagesProtectionRuleInputBuilder builder(final GitLabCreatePackagesProtectionRuleInput from) {
        return new GitLabCreatePackagesProtectionRuleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .packageNamePattern(from.packageNamePattern())
                .packageType(from.packageType())
                .minimumAccessLevelForDelete(from.minimumAccessLevelForDelete())
                .minimumAccessLevelForPush(from.minimumAccessLevelForPush());
    }

    public GitLabCreatePackagesProtectionRuleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreatePackagesProtectionRuleInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCreatePackagesProtectionRuleInputBuilder packageNamePattern(final String packageNamePattern) {
        this.packageNamePattern = packageNamePattern;
        return this;
    }

    public GitLabCreatePackagesProtectionRuleInputBuilder packageType(final GitLabPackagesProtectionRulePackageType packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitLabCreatePackagesProtectionRuleInputBuilder minimumAccessLevelForDelete(final GitLabPackagesProtectionRuleAccessLevelForDelete minimumAccessLevelForDelete) {
        this.minimumAccessLevelForDelete = minimumAccessLevelForDelete;
        return this;
    }

    public GitLabCreatePackagesProtectionRuleInputBuilder minimumAccessLevelForPush(final GitLabPackagesProtectionRuleAccessLevel minimumAccessLevelForPush) {
        this.minimumAccessLevelForPush = minimumAccessLevelForPush;
        return this;
    }

    public GitLabCreatePackagesProtectionRuleInput build() {
        return new GitLabCreatePackagesProtectionRuleInput(clientMutationId, projectPath, packageNamePattern, packageType, minimumAccessLevelForDelete, minimumAccessLevelForPush);
    }
}
