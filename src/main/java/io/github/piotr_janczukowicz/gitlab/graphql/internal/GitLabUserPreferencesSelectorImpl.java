package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEmojiSkinTone;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExtensionsMarketplaceOptInStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsDashboardListType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationGroupProjectDisplay;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationGroupProjectSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSidebarNavigationMode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserFirstDayOfWeek;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserPreferencesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityPipelineIdType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUserPreferencesSelectorImpl implements GitLabUserPreferencesSelector {

    private final Cursor cursor;

    GitLabUserPreferencesSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duoDefaultNamespace(
            final Function<GitLabNamespaceSelector, R> selection) {
        return cursor.object("duoDefaultNamespace", child -> selection.apply(new GitLabNamespaceSelectorImpl(child)));
    }

    @Override
    public GitLabEmojiSkinTone emojiSkinTone() {
        return cursor.requiredScalar(
                "emojiSkinTone", LeafType.ofEnum(GitLabEmojiSkinTone::of, GitLabEmojiSkinTone.DEFAULT));
    }

    @Override
    public GitLabExtensionsMarketplaceOptInStatus extensionsMarketplaceOptInStatus() {
        return cursor.requiredScalar(
                "extensionsMarketplaceOptInStatus",
                LeafType.ofEnum(
                        GitLabExtensionsMarketplaceOptInStatus::of, GitLabExtensionsMarketplaceOptInStatus.UNSET));
    }

    @Override
    public @Nullable GitLabUserFirstDayOfWeek firstDayOfWeek() {
        return cursor.scalar(
                "firstDayOfWeek", LeafType.ofEnum(GitLabUserFirstDayOfWeek::of, GitLabUserFirstDayOfWeek.SUNDAY));
    }

    @Override
    public @Nullable GitLabIssueSort issuesSort() {
        return cursor.scalar("issuesSort", LeafType.ofEnum(GitLabIssueSort::of, GitLabIssueSort.DUE_DATE_ASC));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R knowledgeGraphGoverningNamespace(
            final Function<GitLabNamespaceSelector, R> selection) {
        return cursor.object(
                "knowledgeGraphGoverningNamespace", child -> selection.apply(new GitLabNamespaceSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabMergeRequestsDashboardListType mergeRequestDashboardListType() {
        return cursor.scalar(
                "mergeRequestDashboardListType",
                LeafType.ofEnum(
                        GitLabMergeRequestsDashboardListType::of, GitLabMergeRequestsDashboardListType.ACTION_BASED));
    }

    @Override
    public @Nullable Boolean mergeRequestDashboardShowDrafts() {
        return cursor.scalar("mergeRequestDashboardShowDrafts", LeafType.BOOLEAN);
    }

    @Override
    public GitLabJson orbitSettings() {
        return cursor.requiredScalar("orbitSettings", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public GitLabOrganizationGroupProjectDisplay organizationGroupsProjectsDisplay() {
        return cursor.requiredScalar(
                "organizationGroupsProjectsDisplay",
                LeafType.ofEnum(
                        GitLabOrganizationGroupProjectDisplay::of, GitLabOrganizationGroupProjectDisplay.PROJECTS));
    }

    @Override
    public @Nullable GitLabOrganizationGroupProjectSort organizationGroupsProjectsSort() {
        return cursor.scalar(
                "organizationGroupsProjectsSort",
                LeafType.ofEnum(GitLabOrganizationGroupProjectSort::of, GitLabOrganizationGroupProjectSort.NAME_DESC));
    }

    @Override
    public boolean policyAdvancedEditor() {
        return cursor.requiredScalar("policyAdvancedEditor", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabProjectSort projectsSort() {
        return cursor.scalar("projectsSort", LeafType.ofEnum(GitLabProjectSort::of, GitLabProjectSort.ID_ASC));
    }

    @Override
    public GitLabSidebarNavigationMode sidebarNavigationMode() {
        return cursor.requiredScalar(
                "sidebarNavigationMode",
                LeafType.ofEnum(GitLabSidebarNavigationMode::of, GitLabSidebarNavigationMode.COMPACT));
    }

    @Override
    public @Nullable String timezone() {
        return cursor.scalar("timezone", LeafType.STRING);
    }

    @Deprecated(since = "19.5")
    @Override
    public @Nullable Boolean useWorkItemsView() {
        return cursor.scalar("useWorkItemsView", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabVisibilityPipelineIdType visibilityPipelineIdType() {
        return cursor.scalar(
                "visibilityPipelineIdType",
                LeafType.ofEnum(GitLabVisibilityPipelineIdType::of, GitLabVisibilityPipelineIdType.ID));
    }

    @Override
    public boolean wikiUseAutoCommitMessage() {
        return cursor.requiredScalar("wikiUseAutoCommitMessage", LeafType.BOOLEAN);
    }

    @Override
    public GitLabJson workItemsDisplaySettings() {
        return cursor.requiredScalar(
                "workItemsDisplaySettings", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }
}
