package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabUserPreferencesSelector {

    <R extends @Nullable Object> @Nullable R duoDefaultNamespace(Function<GitLabNamespaceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    GitLabEmojiSkinTone emojiSkinTone();

    GitLabExtensionsMarketplaceOptInStatus extensionsMarketplaceOptInStatus();

    @Nullable GitLabUserFirstDayOfWeek firstDayOfWeek();

    @Nullable GitLabIssueSort issuesSort();

    <R extends @Nullable Object> @Nullable R knowledgeGraphGoverningNamespace(
            Function<GitLabNamespaceSelector, R> selection);

    @Nullable GitLabMergeRequestsDashboardListType mergeRequestDashboardListType();

    @Nullable Boolean mergeRequestDashboardShowDrafts();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    GitLabJson orbitSettings();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    GitLabOrganizationGroupProjectDisplay organizationGroupsProjectsDisplay();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabOrganizationGroupProjectSort organizationGroupsProjectsSort();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean policyAdvancedEditor();

    @Nullable GitLabProjectSort projectsSort();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    GitLabSidebarNavigationMode sidebarNavigationMode();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String timezone();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.5")
    @Nullable Boolean useWorkItemsView();

    @Nullable GitLabVisibilityPipelineIdType visibilityPipelineIdType();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean wikiUseAutoCommitMessage();

    GitLabJson workItemsDisplaySettings();
}
