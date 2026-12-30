package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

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
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityPipelineIdType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabUserPreferencesSelectorImplTest {

    private static final String RESPONSE = "{" + "\"duoDefaultNamespace\":{\"achievementsPath\": \"x\"}" + ","
            + "\"emojiSkinTone\":\"DEFAULT\"" + "," + "\"extensionsMarketplaceOptInStatus\":\"UNSET\"" + ","
            + "\"firstDayOfWeek\":\"SUNDAY\"" + "," + "\"issuesSort\":\"DUE_DATE_ASC\"" + ","
            + "\"knowledgeGraphGoverningNamespace\":{\"achievementsPath\": \"x\"}" + ","
            + "\"mergeRequestDashboardListType\":\"ACTION_BASED\"" + "," + "\"mergeRequestDashboardShowDrafts\":true"
            + "," + "\"orbitSettings\":\"text\"" + "," + "\"organizationGroupsProjectsDisplay\":\"PROJECTS\"" + ","
            + "\"organizationGroupsProjectsSort\":\"NAME_DESC\"" + "," + "\"policyAdvancedEditor\":true" + ","
            + "\"projectsSort\":\"ID_ASC\"" + "," + "\"sidebarNavigationMode\":\"COMPACT\"" + "," + "\"timezone\":\"x\""
            + "," + "\"useWorkItemsView\":true" + "," + "\"visibilityPipelineIdType\":\"ID\"" + ","
            + "\"wikiUseAutoCommitMessage\":true" + "," + "\"workItemsDisplaySettings\":\"text\"" + "}";

    private static List<Object> readWithArguments(final GitLabUserPreferencesSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.duoDefaultNamespace(GitLabNamespaceSelector::achievementsPath));
        values.add(selector.emojiSkinTone());
        values.add(selector.extensionsMarketplaceOptInStatus());
        values.add(selector.firstDayOfWeek());
        values.add(selector.issuesSort());
        values.add(selector.knowledgeGraphGoverningNamespace(GitLabNamespaceSelector::achievementsPath));
        values.add(selector.mergeRequestDashboardListType());
        values.add(selector.mergeRequestDashboardShowDrafts());
        values.add(selector.orbitSettings());
        values.add(selector.organizationGroupsProjectsDisplay());
        values.add(selector.organizationGroupsProjectsSort());
        values.add(selector.policyAdvancedEditor());
        values.add(selector.projectsSort());
        values.add(selector.sidebarNavigationMode());
        values.add(selector.timezone());
        values.add(selector.useWorkItemsView());
        values.add(selector.visibilityPipelineIdType());
        values.add(selector.wikiUseAutoCommitMessage());
        values.add(selector.workItemsDisplaySettings());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUserPreferencesSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUserPreferencesSelectorImpl::new,
                GitLabUserPreferencesSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        GitLabEmojiSkinTone.DEFAULT,
                        GitLabExtensionsMarketplaceOptInStatus.UNSET,
                        GitLabUserFirstDayOfWeek.SUNDAY,
                        GitLabIssueSort.DUE_DATE_ASC,
                        "x",
                        GitLabMergeRequestsDashboardListType.ACTION_BASED,
                        true,
                        GitLabJson.of("text"),
                        GitLabOrganizationGroupProjectDisplay.PROJECTS,
                        GitLabOrganizationGroupProjectSort.NAME_DESC,
                        true,
                        GitLabProjectSort.ID_ASC,
                        GitLabSidebarNavigationMode.COMPACT,
                        "x",
                        true,
                        GitLabVisibilityPipelineIdType.ID,
                        true,
                        GitLabJson.of("text"));
    }
}
