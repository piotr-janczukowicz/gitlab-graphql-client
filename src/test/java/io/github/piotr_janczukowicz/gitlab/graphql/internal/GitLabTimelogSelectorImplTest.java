package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelogPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTimelogSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"issue\":{\"blocked\": true}" + ","
            + "\"mergeRequest\":{\"allowCollaboration\": true}" + "," + "\"note\":{\"agentSessionAction\": \"STARTED\"}"
            + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"spentAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"summary\":\"x\"" + "," + "\"timeSpent\":1" + "," + "\"user\":{\"active\": true}" + ","
            + "\"userPermissions\":{\"adminTimelog\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabTimelogSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.issue(GitLabIssueSelector::blocked));
        values.add(selector.mergeRequest(GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.note(GitLabNoteSelector::agentSessionAction));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.spentAt());
        values.add(selector.summary());
        values.add(selector.timeSpent());
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.userPermissions(GitLabTimelogPermissionsSelector::adminTimelog));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTimelogSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabTimelogSelectorImpl::new, GitLabTimelogSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        true,
                        true,
                        GitLabDuoWorkflowAgentSessionAction.STARTED,
                        1.5,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        1,
                        true,
                        true);
    }
}
