package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBulkToolRuleInputBuilder {

    private String toolId;
    private GitLabAiToolPermission webAccess;
    private GitLabAiToolPermission localAccess;
    private GitLabAiBackgroundToolPermission backgroundAccess;
    private GitLabAiToolPermission externalSurfaceAccess;

    private GitLabBulkToolRuleInputBuilder() {}

    public static GitLabBulkToolRuleInputBuilder builder() {
        return new GitLabBulkToolRuleInputBuilder();
    }

    public static GitLabBulkToolRuleInputBuilder builder(final GitLabBulkToolRuleInput from) {
        return new GitLabBulkToolRuleInputBuilder()
                .toolId(from.toolId())
                .webAccess(from.webAccess())
                .localAccess(from.localAccess())
                .backgroundAccess(from.backgroundAccess())
                .externalSurfaceAccess(from.externalSurfaceAccess());
    }

    public GitLabBulkToolRuleInputBuilder toolId(final String toolId) {
        this.toolId = toolId;
        return this;
    }

    public GitLabBulkToolRuleInputBuilder webAccess(final GitLabAiToolPermission webAccess) {
        this.webAccess = webAccess;
        return this;
    }

    public GitLabBulkToolRuleInputBuilder localAccess(final GitLabAiToolPermission localAccess) {
        this.localAccess = localAccess;
        return this;
    }

    public GitLabBulkToolRuleInputBuilder backgroundAccess(final GitLabAiBackgroundToolPermission backgroundAccess) {
        this.backgroundAccess = backgroundAccess;
        return this;
    }

    public GitLabBulkToolRuleInputBuilder externalSurfaceAccess(final GitLabAiToolPermission externalSurfaceAccess) {
        this.externalSurfaceAccess = externalSurfaceAccess;
        return this;
    }

    public GitLabBulkToolRuleInput build() {
        return new GitLabBulkToolRuleInput(toolId, webAccess, localAccess, backgroundAccess, externalSurfaceAccess);
    }
}
