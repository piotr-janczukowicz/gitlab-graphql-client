package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuickActionsStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRepositionImageDiffNotePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"note\":{\"agentSessionAction\": \"STARTED\"}" + ","
            + "\"quickActionsStatus\":{\"commandNames\": [\"x\"]}" + "}";

    private static List<Object> readWithArguments(final GitLabRepositionImageDiffNotePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.note(GitLabNoteSelector::agentSessionAction));
        values.add(selector.quickActionsStatus(GitLabQuickActionsStatusSelector::commandNames));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabRepositionImageDiffNotePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabRepositionImageDiffNotePayloadSelectorImpl::new,
                GitLabRepositionImageDiffNotePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly("x", List.of("x"), GitLabDuoWorkflowAgentSessionAction.STARTED, List.of("x"));
    }
}
