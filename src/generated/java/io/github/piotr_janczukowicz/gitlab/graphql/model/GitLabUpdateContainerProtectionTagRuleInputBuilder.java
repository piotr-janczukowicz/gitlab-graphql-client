package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabUpdateContainerProtectionTagRuleInputBuilder {

    private String clientMutationId;
    private String id;
    private String tagNamePattern;
    private OptionalNull<GitLabContainerProtectionTagRuleAccessLevel> minimumAccessLevelForDelete;
    private OptionalNull<GitLabContainerProtectionTagRuleAccessLevel> minimumAccessLevelForPush;

    private GitLabUpdateContainerProtectionTagRuleInputBuilder() {}

    public static GitLabUpdateContainerProtectionTagRuleInputBuilder builder() {
        return new GitLabUpdateContainerProtectionTagRuleInputBuilder();
    }

    public static GitLabUpdateContainerProtectionTagRuleInputBuilder builder(final GitLabUpdateContainerProtectionTagRuleInput from) {
        return new GitLabUpdateContainerProtectionTagRuleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .tagNamePattern(from.tagNamePattern())
                .minimumAccessLevelForDelete(from.minimumAccessLevelForDelete())
                .minimumAccessLevelForPush(from.minimumAccessLevelForPush());
    }

    public GitLabUpdateContainerProtectionTagRuleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateContainerProtectionTagRuleInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabUpdateContainerProtectionTagRuleInputBuilder tagNamePattern(final String tagNamePattern) {
        this.tagNamePattern = tagNamePattern;
        return this;
    }

    public GitLabUpdateContainerProtectionTagRuleInputBuilder minimumAccessLevelForDelete(final OptionalNull<GitLabContainerProtectionTagRuleAccessLevel> minimumAccessLevelForDelete) {
        this.minimumAccessLevelForDelete = minimumAccessLevelForDelete;
        return this;
    }

    public GitLabUpdateContainerProtectionTagRuleInputBuilder minimumAccessLevelForPush(final OptionalNull<GitLabContainerProtectionTagRuleAccessLevel> minimumAccessLevelForPush) {
        this.minimumAccessLevelForPush = minimumAccessLevelForPush;
        return this;
    }

    public GitLabUpdateContainerProtectionTagRuleInput build() {
        return new GitLabUpdateContainerProtectionTagRuleInput(clientMutationId, id, tagNamePattern, minimumAccessLevelForDelete, minimumAccessLevelForPush);
    }
}
