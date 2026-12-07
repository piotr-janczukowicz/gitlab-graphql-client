package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelogPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemTimelogSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"note\":{\"agentSessionAction\": \"STARTED\"}"
            + "," + "\"spentAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"summary\":\"x\"" + "," + "\"timeSpent\":1" + ","
            + "\"user\":{\"active\": true}" + "," + "\"userPermissions\":{\"adminTimelog\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemTimelogSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.note(GitLabNoteSelector::agentSessionAction));
        values.add(selector.spentAt());
        values.add(selector.summary());
        values.add(selector.timeSpent());
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.userPermissions(GitLabTimelogPermissionsSelector::adminTimelog));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemTimelogSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemTimelogSelectorImpl::new,
                GitLabWorkItemTimelogSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        GitLabDuoWorkflowAgentSessionAction.STARTED,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        1,
                        true,
                        true);
    }
}
