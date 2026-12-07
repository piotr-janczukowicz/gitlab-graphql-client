package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowNoteLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowNoteLinkSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"linkType\":\"CREATED\"" + "," + "\"note\":{\"agentSessionAction\": \"STARTED\"}" + ","
            + "\"workflow\":{\"agentName\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabDuoWorkflowNoteLinkSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.linkType());
        values.add(selector.note(GitLabNoteSelector::agentSessionAction));
        values.add(selector.workflow(GitLabDuoWorkflowSelector::agentName));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowNoteLinkSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowNoteLinkSelectorImpl::new,
                GitLabDuoWorkflowNoteLinkSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabDuoWorkflowNoteLinkType.CREATED,
                        GitLabDuoWorkflowAgentSessionAction.STARTED,
                        "x");
    }
}
