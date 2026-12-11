package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUpdateAiToolRuleInputBuilder {

    private String clientMutationId;
    private GitLabAiBackgroundToolPermission backgroundAccess;
    private GitLabAiToolPermission externalSurfaceAccess;
    private String fullPath;
    private GitLabAiToolPermission localAccess;
    private String projectPath;
    private String toolId;
    private List<GitLabAiToolAccessType> unsetAccessTypes;
    private GitLabAiToolPermission webAccess;

    private GitLabUpdateAiToolRuleInputBuilder() {}

    public static GitLabUpdateAiToolRuleInputBuilder builder() {
        return new GitLabUpdateAiToolRuleInputBuilder();
    }

    public static GitLabUpdateAiToolRuleInputBuilder builder(final GitLabUpdateAiToolRuleInput from) {
        return new GitLabUpdateAiToolRuleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .backgroundAccess(from.backgroundAccess())
                .externalSurfaceAccess(from.externalSurfaceAccess())
                .fullPath(from.fullPath())
                .localAccess(from.localAccess())
                .projectPath(from.projectPath())
                .toolId(from.toolId())
                .unsetAccessTypes(from.unsetAccessTypes())
                .webAccess(from.webAccess());
    }

    public GitLabUpdateAiToolRuleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateAiToolRuleInputBuilder backgroundAccess(final GitLabAiBackgroundToolPermission backgroundAccess) {
        this.backgroundAccess = backgroundAccess;
        return this;
    }

    public GitLabUpdateAiToolRuleInputBuilder externalSurfaceAccess(final GitLabAiToolPermission externalSurfaceAccess) {
        this.externalSurfaceAccess = externalSurfaceAccess;
        return this;
    }

    public GitLabUpdateAiToolRuleInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabUpdateAiToolRuleInputBuilder localAccess(final GitLabAiToolPermission localAccess) {
        this.localAccess = localAccess;
        return this;
    }

    public GitLabUpdateAiToolRuleInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabUpdateAiToolRuleInputBuilder toolId(final String toolId) {
        this.toolId = toolId;
        return this;
    }

    public GitLabUpdateAiToolRuleInputBuilder unsetAccessTypes(final List<GitLabAiToolAccessType> unsetAccessTypes) {
        this.unsetAccessTypes = unsetAccessTypes;
        return this;
    }

    public GitLabUpdateAiToolRuleInputBuilder webAccess(final GitLabAiToolPermission webAccess) {
        this.webAccess = webAccess;
        return this;
    }

    public GitLabUpdateAiToolRuleInput build() {
        return new GitLabUpdateAiToolRuleInput(clientMutationId, backgroundAccess, externalSurfaceAccess, fullPath, localAccess, projectPath, toolId, unsetAccessTypes, webAccess);
    }
}
