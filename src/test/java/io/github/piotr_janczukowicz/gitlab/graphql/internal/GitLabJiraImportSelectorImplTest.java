package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabJiraImportSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"failedToImportCount\":1" + "," + "\"importedIssuesCount\":1" + "," + "\"jiraProjectKey\":\"x\"" + ","
            + "\"scheduledAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"scheduledBy\":{\"active\": true}" + ","
            + "\"totalIssueCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabJiraImportSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.failedToImportCount());
        values.add(selector.importedIssuesCount());
        values.add(selector.jiraProjectKey());
        values.add(selector.scheduledAt());
        values.add(selector.scheduledBy(GitLabUserCoreSelector::active));
        values.add(selector.totalIssueCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabJiraImportSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabJiraImportSelectorImpl::new, GitLabJiraImportSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1,
                        1,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        1);
    }
}
