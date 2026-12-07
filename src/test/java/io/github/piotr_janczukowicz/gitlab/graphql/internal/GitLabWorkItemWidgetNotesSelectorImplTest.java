package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotesFilterType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDiscussionsSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetNotesDiscussionsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetNotesNotesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetNotesSelectorImplTest {

    private static final String RESPONSE = "{" + "\"discussionLocked\":true" + ","
            + "\"discussions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"notes\":{\"nodes\": [{\"agentSessionAction\": \"STARTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetNotesSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.discussionLocked());
        values.add(selector.discussions(
                Paging.first(1),
                GitLabWorkItemWidgetNotesDiscussionsFilterBuilder.builder()
                        .filter(GitLabNotesFilterType.ALL_NOTES)
                        .sort(GitLabWorkItemDiscussionsSort.CREATED_ASC)
                        .build(),
                GitLabDiscussionSelector::createdAt));
        values.add(selector.notes(
                Paging.first(1),
                GitLabWorkItemWidgetNotesNotesFilterBuilder.builder()
                        .filter(GitLabNotesFilterType.ALL_NOTES)
                        .build(),
                GitLabNoteSelector::agentSessionAction));
        values.add(selector.type());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabWorkItemWidgetNotesSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.discussions(Paging.first(1), GitLabDiscussionSelector::createdAt));
        values.add(selector.notes(Paging.first(1), GitLabNoteSelector::agentSessionAction));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetNotesSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetNotesSelectorImpl::new,
                GitLabWorkItemWidgetNotesSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null),
                        new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null),
                        GitLabWorkItemWidgetType.AGENT_PLAN);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetNotesSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetNotesSelectorImpl::new,
                GitLabWorkItemWidgetNotesSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null),
                        new Connection<>(List.of(GitLabDuoWorkflowAgentSessionAction.STARTED), false, null));
    }
}
