package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabUserPreferencesUpdateInputBuilder {

    private String clientMutationId;
    private GitLabEmojiSkinTone emojiSkinTone;
    private GitLabExtensionsMarketplaceOptInStatus extensionsMarketplaceOptInStatus;
    private OptionalNull<GitLabUserFirstDayOfWeek> firstDayOfWeek;
    private GitLabIssueSort issuesSort;
    private GitLabMergeRequestsDashboardListType mergeRequestDashboardListType;
    private Boolean mergeRequestDashboardShowDrafts;
    private GitLabMergeRequestSort mergeRequestsSort;
    private GitLabSidebarNavigationMode sidebarNavigationMode;
    private Boolean useWorkItemsView;
    private GitLabVisibilityPipelineIdType visibilityPipelineIdType;
    private GitLabProjectSort projectsSort;
    private GitLabOrganizationGroupProjectSort organizationGroupsProjectsSort;
    private GitLabOrganizationGroupProjectDisplay organizationGroupsProjectsDisplay;
    private GitLabJson workItemsDisplaySettings;
    private GitLabJson orbitSettings;
    private Boolean wikiUseAutoCommitMessage;
    private Integer duoDefaultNamespaceId;
    private Integer knowledgeGraphGoverningNamespaceId;
    private Boolean policyAdvancedEditor;

    private GitLabUserPreferencesUpdateInputBuilder() {}

    public static GitLabUserPreferencesUpdateInputBuilder builder() {
        return new GitLabUserPreferencesUpdateInputBuilder();
    }

    public static GitLabUserPreferencesUpdateInputBuilder builder(final GitLabUserPreferencesUpdateInput from) {
        return new GitLabUserPreferencesUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .emojiSkinTone(from.emojiSkinTone())
                .extensionsMarketplaceOptInStatus(from.extensionsMarketplaceOptInStatus())
                .firstDayOfWeek(from.firstDayOfWeek())
                .issuesSort(from.issuesSort())
                .mergeRequestDashboardListType(from.mergeRequestDashboardListType())
                .mergeRequestDashboardShowDrafts(from.mergeRequestDashboardShowDrafts())
                .mergeRequestsSort(from.mergeRequestsSort())
                .sidebarNavigationMode(from.sidebarNavigationMode())
                .useWorkItemsView(from.useWorkItemsView())
                .visibilityPipelineIdType(from.visibilityPipelineIdType())
                .projectsSort(from.projectsSort())
                .organizationGroupsProjectsSort(from.organizationGroupsProjectsSort())
                .organizationGroupsProjectsDisplay(from.organizationGroupsProjectsDisplay())
                .workItemsDisplaySettings(from.workItemsDisplaySettings())
                .orbitSettings(from.orbitSettings())
                .wikiUseAutoCommitMessage(from.wikiUseAutoCommitMessage())
                .duoDefaultNamespaceId(from.duoDefaultNamespaceId())
                .knowledgeGraphGoverningNamespaceId(from.knowledgeGraphGoverningNamespaceId())
                .policyAdvancedEditor(from.policyAdvancedEditor());
    }

    public GitLabUserPreferencesUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUserPreferencesUpdateInputBuilder emojiSkinTone(final GitLabEmojiSkinTone emojiSkinTone) {
        this.emojiSkinTone = emojiSkinTone;
        return this;
    }

    public GitLabUserPreferencesUpdateInputBuilder extensionsMarketplaceOptInStatus(final GitLabExtensionsMarketplaceOptInStatus extensionsMarketplaceOptInStatus) {
        this.extensionsMarketplaceOptInStatus = extensionsMarketplaceOptInStatus;
        return this;
    }

    public GitLabUserPreferencesUpdateInputBuilder firstDayOfWeek(final OptionalNull<GitLabUserFirstDayOfWeek> firstDayOfWeek) {
        this.firstDayOfWeek = firstDayOfWeek;
        return this;
    }

    public GitLabUserPreferencesUpdateInputBuilder issuesSort(final GitLabIssueSort issuesSort) {
        this.issuesSort = issuesSort;
        return this;
    }

    public GitLabUserPreferencesUpdateInputBuilder mergeRequestDashboardListType(final GitLabMergeRequestsDashboardListType mergeRequestDashboardListType) {
        this.mergeRequestDashboardListType = mergeRequestDashboardListType;
        return this;
    }

    public GitLabUserPreferencesUpdateInputBuilder mergeRequestDashboardShowDrafts(final Boolean mergeRequestDashboardShowDrafts) {
        this.mergeRequestDashboardShowDrafts = mergeRequestDashboardShowDrafts;
        return this;
    }

    public GitLabUserPreferencesUpdateInputBuilder mergeRequestsSort(final GitLabMergeRequestSort mergeRequestsSort) {
        this.mergeRequestsSort = mergeRequestsSort;
        return this;
    }

    public GitLabUserPreferencesUpdateInputBuilder sidebarNavigationMode(final GitLabSidebarNavigationMode sidebarNavigationMode) {
        this.sidebarNavigationMode = sidebarNavigationMode;
        return this;
    }

    public GitLabUserPreferencesUpdateInputBuilder useWorkItemsView(final Boolean useWorkItemsView) {
        this.useWorkItemsView = useWorkItemsView;
        return this;
    }

    public GitLabUserPreferencesUpdateInputBuilder visibilityPipelineIdType(final GitLabVisibilityPipelineIdType visibilityPipelineIdType) {
        this.visibilityPipelineIdType = visibilityPipelineIdType;
        return this;
    }

    public GitLabUserPreferencesUpdateInputBuilder projectsSort(final GitLabProjectSort projectsSort) {
        this.projectsSort = projectsSort;
        return this;
    }

    public GitLabUserPreferencesUpdateInputBuilder organizationGroupsProjectsSort(final GitLabOrganizationGroupProjectSort organizationGroupsProjectsSort) {
        this.organizationGroupsProjectsSort = organizationGroupsProjectsSort;
        return this;
    }

    public GitLabUserPreferencesUpdateInputBuilder organizationGroupsProjectsDisplay(final GitLabOrganizationGroupProjectDisplay organizationGroupsProjectsDisplay) {
        this.organizationGroupsProjectsDisplay = organizationGroupsProjectsDisplay;
        return this;
    }

    public GitLabUserPreferencesUpdateInputBuilder workItemsDisplaySettings(final GitLabJson workItemsDisplaySettings) {
        this.workItemsDisplaySettings = workItemsDisplaySettings;
        return this;
    }

    public GitLabUserPreferencesUpdateInputBuilder orbitSettings(final GitLabJson orbitSettings) {
        this.orbitSettings = orbitSettings;
        return this;
    }

    public GitLabUserPreferencesUpdateInputBuilder wikiUseAutoCommitMessage(final Boolean wikiUseAutoCommitMessage) {
        this.wikiUseAutoCommitMessage = wikiUseAutoCommitMessage;
        return this;
    }

    public GitLabUserPreferencesUpdateInputBuilder duoDefaultNamespaceId(final Integer duoDefaultNamespaceId) {
        this.duoDefaultNamespaceId = duoDefaultNamespaceId;
        return this;
    }

    public GitLabUserPreferencesUpdateInputBuilder knowledgeGraphGoverningNamespaceId(final Integer knowledgeGraphGoverningNamespaceId) {
        this.knowledgeGraphGoverningNamespaceId = knowledgeGraphGoverningNamespaceId;
        return this;
    }

    public GitLabUserPreferencesUpdateInputBuilder policyAdvancedEditor(final Boolean policyAdvancedEditor) {
        this.policyAdvancedEditor = policyAdvancedEditor;
        return this;
    }

    public GitLabUserPreferencesUpdateInput build() {
        return new GitLabUserPreferencesUpdateInput(clientMutationId, emojiSkinTone, extensionsMarketplaceOptInStatus, firstDayOfWeek, issuesSort, mergeRequestDashboardListType, mergeRequestDashboardShowDrafts, mergeRequestsSort, sidebarNavigationMode, useWorkItemsView, visibilityPipelineIdType, projectsSort, organizationGroupsProjectsSort, organizationGroupsProjectsDisplay, workItemsDisplaySettings, orbitSettings, wikiUseAutoCommitMessage, duoDefaultNamespaceId, knowledgeGraphGoverningNamespaceId, policyAdvancedEditor);
    }
}
