package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommentTemplatePathSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectNamespaceLinksSelectorImplTest {

    private static final String RESPONSE = "{" + "\"autocompleteAwardEmojisPath\":\"x\"" + ","
            + "\"calendarPath\":\"x\"" + "," + "\"contributionGuidePath\":\"x\"" + "," + "\"emailsHelpPagePath\":\"x\""
            + "," + "\"epicsList\":\"x\"" + "," + "\"epicsListPath\":\"x\"" + "," + "\"exportCsvPath\":\"x\"" + ","
            + "\"groupIssues\":\"x\"" + "," + "\"groupPath\":\"x\"" + "," + "\"issuesList\":\"x\"" + ","
            + "\"issuesListPath\":\"x\"" + "," + "\"issuesSettings\":\"x\"" + "," + "\"labelsFetch\":\"x\"" + ","
            + "\"labelsManage\":\"x\"" + "," + "\"markdownHelpPath\":\"x\"" + "," + "\"namespaceFullPath\":\"x\"" + ","
            + "\"newCommentTemplate\":[{\"href\": \"x\"}]" + "," + "\"newIssuePath\":\"x\"" + ","
            + "\"newProject\":\"x\"" + "," + "\"newTrialPath\":\"x\"" + "," + "\"newWorkItemEmailAddress\":\"x\"" + ","
            + "\"projectImportJiraPath\":\"x\"" + "," + "\"quickActionsHelpPath\":\"x\"" + "," + "\"register\":\"x\""
            + "," + "\"releasesPath\":\"x\"" + "," + "\"reportAbuse\":\"x\"" + "," + "\"rssPath\":\"x\"" + ","
            + "\"signIn\":\"x\"" + "," + "\"userExportEmail\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabProjectNamespaceLinksSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.autocompleteAwardEmojisPath());
        values.add(selector.calendarPath());
        values.add(selector.contributionGuidePath());
        values.add(selector.emailsHelpPagePath());
        values.add(selector.epicsList());
        values.add(selector.epicsListPath());
        values.add(selector.exportCsvPath());
        values.add(selector.groupIssues());
        values.add(selector.groupPath());
        values.add(selector.issuesList());
        values.add(selector.issuesListPath());
        values.add(selector.issuesSettings());
        values.add(selector.labelsFetch());
        values.add(selector.labelsManage());
        values.add(selector.markdownHelpPath());
        values.add(selector.namespaceFullPath());
        values.add(selector.newCommentTemplate(GitLabCommentTemplatePathSelector::href));
        values.add(selector.newIssuePath());
        values.add(selector.newProject());
        values.add(selector.newTrialPath());
        values.add(selector.newWorkItemEmailAddress());
        values.add(selector.projectImportJiraPath());
        values.add(selector.quickActionsHelpPath());
        values.add(selector.register());
        values.add(selector.releasesPath());
        values.add(selector.reportAbuse());
        values.add(selector.rssPath());
        values.add(selector.signIn());
        values.add(selector.userExportEmail());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectNamespaceLinksSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectNamespaceLinksSelectorImpl::new,
                GitLabProjectNamespaceLinksSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        List.of("x"),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x");
    }
}
