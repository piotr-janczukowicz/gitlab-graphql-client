package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoMessageKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoMessageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowCheckpointWriteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowEventMessagesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatus;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabDuoWorkflowEventSelectorImplTest {

    private static final String RESPONSE = "{" + "\"checkpoint\":\"x\"" + "," + "\"checkpointNs\":\"x\"" + ","
            + "\"checkpointWrites\":[{\"channel\": \"x\"}]" + "," + "\"compressedCheckpoint\":\"x\"" + ","
            + "\"currentThread\":1" + "," + "\"duoMessages\":[{\"alternativeCount\": 1}]" + "," + "\"errors\":[\"x\"]"
            + "," + "\"executionStatus\":\"x\"" + "," + "\"lastDuoMessage\":{\"alternativeCount\": 1}" + ","
            + "\"latestTodoDuoMessage\":{\"alternativeCount\": 1}" + ","
            + "\"messages\":{\"nodes\": [{\"alternativeCount\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"metadata\":\"x\"" + "," + "\"parentTs\":\"x\"" + "," + "\"threadTs\":\"x\"" + ","
            + "\"workflowDefinition\":\"x\"" + "," + "\"workflowGoal\":\"x\"" + "," + "\"workflowStatus\":\"CREATED\""
            + "}";

    private static List<Object> readWithArguments(final GitLabDuoWorkflowEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.checkpoint());
        values.add(selector.checkpointNs());
        values.add(selector.checkpointWrites(GitLabDuoWorkflowCheckpointWriteSelector::channel));
        values.add(selector.compressedCheckpoint());
        values.add(selector.currentThread());
        values.add(selector.duoMessages(GitLabDuoMessageSelector::alternativeCount));
        values.add(selector.errors());
        values.add(selector.executionStatus());
        values.add(selector.lastDuoMessage(GitLabDuoMessageSelector::alternativeCount));
        values.add(selector.latestTodoDuoMessage(GitLabDuoMessageSelector::alternativeCount));
        values.add(selector.messages(
                Paging.first(1),
                GitLabDuoWorkflowEventMessagesFilterBuilder.builder()
                        .includePendingRequests(true)
                        .kinds(List.of(GitLabDuoMessageKind.PROMPT))
                        .search("x")
                        .build(),
                GitLabDuoMessageSelector::alternativeCount));
        values.add(selector.metadata());
        values.add(selector.parentTs());
        values.add(selector.threadTs());
        values.add(selector.workflowDefinition());
        values.add(selector.workflowGoal());
        values.add(selector.workflowStatus());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabDuoWorkflowEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.messages(Paging.first(1), GitLabDuoMessageSelector::alternativeCount));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowEventSelectorImpl::new,
                GitLabDuoWorkflowEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        List.of("x"),
                        "x",
                        1,
                        List.of(1),
                        List.of("x"),
                        "x",
                        1,
                        1,
                        new Connection<>(List.of(1), false, null),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        GitLabDuoWorkflowStatus.CREATED);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowEventSelectorImpl::new,
                GitLabDuoWorkflowEventSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(1), false, null));
    }
}
