package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserPreferencesUpdateInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUserPreferencesUpdateInput input =
                GitLabUserPreferencesUpdateInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUserPreferencesUpdateInput input = GitLabUserPreferencesUpdateInputBuilder.builder()
                .clientMutationId("x")
                .emojiSkinTone(GitLabEmojiSkinTone.DEFAULT)
                .extensionsMarketplaceOptInStatus(GitLabExtensionsMarketplaceOptInStatus.UNSET)
                .firstDayOfWeek(OptionalNull.of(GitLabUserFirstDayOfWeek.SUNDAY))
                .issuesSort(GitLabIssueSort.DUE_DATE_ASC)
                .mergeRequestDashboardListType(GitLabMergeRequestsDashboardListType.ACTION_BASED)
                .mergeRequestDashboardShowDrafts(true)
                .mergeRequestsSort(GitLabMergeRequestSort.MERGED_AT_ASC)
                .sidebarNavigationMode(GitLabSidebarNavigationMode.COMPACT)
                .useWorkItemsView(true)
                .visibilityPipelineIdType(GitLabVisibilityPipelineIdType.ID)
                .projectsSort(GitLabProjectSort.ID_ASC)
                .organizationGroupsProjectsSort(GitLabOrganizationGroupProjectSort.NAME_DESC)
                .organizationGroupsProjectsDisplay(GitLabOrganizationGroupProjectDisplay.PROJECTS)
                .workItemsDisplaySettings(GitLabJson.of("text"))
                .orbitSettings(GitLabJson.of("text"))
                .wikiUseAutoCommitMessage(true)
                .duoDefaultNamespaceId(1)
                .knowledgeGraphGoverningNamespaceId(1)
                .policyAdvancedEditor(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("emojiSkinTone", "DEFAULT"),
                        entry("extensionsMarketplaceOptInStatus", "UNSET"),
                        entry("firstDayOfWeek", "SUNDAY"),
                        entry("issuesSort", "DUE_DATE_ASC"),
                        entry("mergeRequestDashboardListType", "ACTION_BASED"),
                        entry("mergeRequestDashboardShowDrafts", true),
                        entry("mergeRequestsSort", "MERGED_AT_ASC"),
                        entry("sidebarNavigationMode", "COMPACT"),
                        entry("useWorkItemsView", true),
                        entry("visibilityPipelineIdType", "ID"),
                        entry("projectsSort", "ID_ASC"),
                        entry("organizationGroupsProjectsSort", "NAME_DESC"),
                        entry("organizationGroupsProjectsDisplay", "PROJECTS"),
                        entry("workItemsDisplaySettings", GitLabJson.of("text")),
                        entry("orbitSettings", GitLabJson.of("text")),
                        entry("wikiUseAutoCommitMessage", true),
                        entry("duoDefaultNamespaceId", 1),
                        entry("knowledgeGraphGoverningNamespaceId", 1),
                        entry("policyAdvancedEditor", true));
    }

    @Test
    void toVariable_shouldSendNull_whenFirstDayOfWeekIsExplicitlyNull() {
        final GitLabUserPreferencesUpdateInput input = GitLabUserPreferencesUpdateInputBuilder.builder()
                .firstDayOfWeek(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("firstDayOfWeek", null);
    }
}
