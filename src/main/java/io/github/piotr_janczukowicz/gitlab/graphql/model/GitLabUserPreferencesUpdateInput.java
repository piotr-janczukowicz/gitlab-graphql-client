package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUserPreferencesUpdateInput(
        @Nullable String clientMutationId,
        @Experimental @Nullable GitLabEmojiSkinTone emojiSkinTone,
        @Nullable GitLabExtensionsMarketplaceOptInStatus extensionsMarketplaceOptInStatus,
        @Nullable OptionalNull<GitLabUserFirstDayOfWeek> firstDayOfWeek,
        @Nullable GitLabIssueSort issuesSort,
        @Nullable GitLabMergeRequestsDashboardListType mergeRequestDashboardListType,
        @Nullable Boolean mergeRequestDashboardShowDrafts,
        @Nullable GitLabMergeRequestSort mergeRequestsSort,
        @Experimental @Nullable GitLabSidebarNavigationMode sidebarNavigationMode,
        @Deprecated(since = "19.5") @Nullable Boolean useWorkItemsView,
        @Nullable GitLabVisibilityPipelineIdType visibilityPipelineIdType,
        @Nullable GitLabProjectSort projectsSort,
        @Experimental @Nullable GitLabOrganizationGroupProjectSort organizationGroupsProjectsSort,
        @Experimental @Nullable GitLabOrganizationGroupProjectDisplay organizationGroupsProjectsDisplay,
        @Experimental @Nullable GitLabJson workItemsDisplaySettings,
        @Experimental @Nullable GitLabJson orbitSettings,
        @Experimental @Nullable Boolean wikiUseAutoCommitMessage,
        @Nullable Integer duoDefaultNamespaceId,
        @Nullable Integer knowledgeGraphGoverningNamespaceId,
        @Experimental @Nullable Boolean policyAdvancedEditor) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("emojiSkinTone", emojiSkinTone, GitLabEmojiSkinTone::value)
                .value(
                        "extensionsMarketplaceOptInStatus",
                        extensionsMarketplaceOptInStatus,
                        GitLabExtensionsMarketplaceOptInStatus::value)
                .clearable("firstDayOfWeek", firstDayOfWeek, GitLabUserFirstDayOfWeek::value)
                .value("issuesSort", issuesSort, GitLabIssueSort::value)
                .value(
                        "mergeRequestDashboardListType",
                        mergeRequestDashboardListType,
                        GitLabMergeRequestsDashboardListType::value)
                .value("mergeRequestDashboardShowDrafts", mergeRequestDashboardShowDrafts)
                .value("mergeRequestsSort", mergeRequestsSort, GitLabMergeRequestSort::value)
                .value("sidebarNavigationMode", sidebarNavigationMode, GitLabSidebarNavigationMode::value)
                .value("useWorkItemsView", useWorkItemsView)
                .value("visibilityPipelineIdType", visibilityPipelineIdType, GitLabVisibilityPipelineIdType::value)
                .value("projectsSort", projectsSort, GitLabProjectSort::value)
                .value(
                        "organizationGroupsProjectsSort",
                        organizationGroupsProjectsSort,
                        GitLabOrganizationGroupProjectSort::value)
                .value(
                        "organizationGroupsProjectsDisplay",
                        organizationGroupsProjectsDisplay,
                        GitLabOrganizationGroupProjectDisplay::value)
                .value("workItemsDisplaySettings", workItemsDisplaySettings)
                .value("orbitSettings", orbitSettings)
                .value("wikiUseAutoCommitMessage", wikiUseAutoCommitMessage)
                .value("duoDefaultNamespaceId", duoDefaultNamespaceId)
                .value("knowledgeGraphGoverningNamespaceId", knowledgeGraphGoverningNamespaceId)
                .value("policyAdvancedEditor", policyAdvancedEditor)
                .build();
    }
}
