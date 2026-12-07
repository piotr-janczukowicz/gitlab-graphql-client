package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementAlertSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffLineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDiscussionSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
            + "\"noteable\":{\"__typename\": \"AlertManagementAlert\", \"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"notes\":{\"nodes\": [{\"agentSessionAction\": \"STARTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"replyId\":\"x\"" + "," + "\"resolvable\":true" + "," + "\"resolved\":true" + ","
            + "\"resolvedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"resolvedBy\":{\"active\": true}" + ","
            + "\"truncatedDiffLines\":[{\"canReceiveSuggestion\": true}]" + ","
            + "\"userPermissions\":{\"resolveNote\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabDiscussionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.noteable(child ->
                child.on(GitLabAlertManagementAlertSelector.class, GitLabAlertManagementAlertSelector::createdAt)));
        values.add(selector.notes(Paging.first(1), GitLabNoteSelector::agentSessionAction));
        values.add(selector.replyId());
        values.add(selector.resolvable());
        values.add(selector.resolved());
        values.add(selector.resolvedAt());
        values.add(selector.resolvedBy(GitLabUserCoreSelector::active));
        values.add(selector.truncatedDiffLines(GitLabDiffLineSelector::canReceiveSuggestion));
        values.add(selector.userPermissions(GitLabDiscussionPermissionsSelector::resolveNote));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDiscussionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDiscussionSelectorImpl::new, GitLabDiscussionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null),
                        "x",
                        true,
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        List.of(true),
                        true);
    }
}
