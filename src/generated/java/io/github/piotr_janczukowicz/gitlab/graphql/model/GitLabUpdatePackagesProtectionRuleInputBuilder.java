package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabUpdatePackagesProtectionRuleInputBuilder {

    private String clientMutationId;
    private String id;
    private String packageNamePattern;
    private GitLabPackagesProtectionRulePackageType packageType;
    private OptionalNull<GitLabPackagesProtectionRuleAccessLevelForDelete> minimumAccessLevelForDelete;
    private OptionalNull<GitLabPackagesProtectionRuleAccessLevel> minimumAccessLevelForPush;

    private GitLabUpdatePackagesProtectionRuleInputBuilder() {}

    public static GitLabUpdatePackagesProtectionRuleInputBuilder builder() {
        return new GitLabUpdatePackagesProtectionRuleInputBuilder();
    }

    public static GitLabUpdatePackagesProtectionRuleInputBuilder builder(final GitLabUpdatePackagesProtectionRuleInput from) {
        return new GitLabUpdatePackagesProtectionRuleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .packageNamePattern(from.packageNamePattern())
                .packageType(from.packageType())
                .minimumAccessLevelForDelete(from.minimumAccessLevelForDelete())
                .minimumAccessLevelForPush(from.minimumAccessLevelForPush());
    }

    public GitLabUpdatePackagesProtectionRuleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdatePackagesProtectionRuleInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabUpdatePackagesProtectionRuleInputBuilder packageNamePattern(final String packageNamePattern) {
        this.packageNamePattern = packageNamePattern;
        return this;
    }

    public GitLabUpdatePackagesProtectionRuleInputBuilder packageType(final GitLabPackagesProtectionRulePackageType packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitLabUpdatePackagesProtectionRuleInputBuilder minimumAccessLevelForDelete(final OptionalNull<GitLabPackagesProtectionRuleAccessLevelForDelete> minimumAccessLevelForDelete) {
        this.minimumAccessLevelForDelete = minimumAccessLevelForDelete;
        return this;
    }

    public GitLabUpdatePackagesProtectionRuleInputBuilder minimumAccessLevelForPush(final OptionalNull<GitLabPackagesProtectionRuleAccessLevel> minimumAccessLevelForPush) {
        this.minimumAccessLevelForPush = minimumAccessLevelForPush;
        return this;
    }

    public GitLabUpdatePackagesProtectionRuleInput build() {
        return new GitLabUpdatePackagesProtectionRuleInput(clientMutationId, id, packageNamePattern, packageType, minimumAccessLevelForDelete, minimumAccessLevelForPush);
    }
}
