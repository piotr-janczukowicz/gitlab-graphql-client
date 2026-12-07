package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelineEventTagTypeSelector;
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
class GitLabTimelineEventTypeSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"action\":\"x\"" + "," + "\"author\":{\"active\": true}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"editable\":true" + "," + "\"id\":\"x\"" + ","
            + "\"incident\":{\"blocked\": true}" + "," + "\"note\":\"x\"" + "," + "\"noteHtml\":\"x\"" + ","
            + "\"occurredAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"promotedFromNote\":{\"agentSessionAction\": \"STARTED\"}" + ","
            + "\"timelineEventTags\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"updatedByUser\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabTimelineEventTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.action());
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.createdAt());
        values.add(selector.editable());
        values.add(selector.id());
        values.add(selector.incident(GitLabIssueSelector::blocked));
        values.add(selector.note());
        values.add(selector.noteHtml());
        values.add(selector.occurredAt());
        values.add(selector.promotedFromNote(GitLabNoteSelector::agentSessionAction));
        values.add(selector.timelineEventTags(Paging.first(1), GitLabTimelineEventTagTypeSelector::id));
        values.add(selector.updatedAt());
        values.add(selector.updatedByUser(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTimelineEventTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTimelineEventTypeSelectorImpl::new,
                GitLabTimelineEventTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x",
                        true,
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabDuoWorkflowAgentSessionAction.STARTED,
                        new Connection<>(List.of("x"), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true);
    }
}
