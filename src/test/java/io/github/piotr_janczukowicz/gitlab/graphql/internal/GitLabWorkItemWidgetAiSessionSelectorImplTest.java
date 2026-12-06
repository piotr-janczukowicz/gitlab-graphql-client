package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentPresenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetAiSessionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"agentPresence\":{\"agentCatalogWebPath\": \"x\"}" + "," + "\"agentPresenceHumanStatus\":\"x\""
                    + "," + "\"agentPresenceStatus\":\"CREATED\"" + "," + "\"canReadDuoWorkflows\":true" + ","
                    + "\"duoWorkflows\":{\"nodes\": [{\"agentName\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetAiSessionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agentPresence(GitLabDuoWorkflowAgentPresenceSelector::agentCatalogWebPath));
        values.add(selector.agentPresenceHumanStatus());
        values.add(selector.agentPresenceStatus());
        values.add(selector.canReadDuoWorkflows());
        values.add(selector.duoWorkflows(Paging.first(1), GitLabDuoWorkflowSelector::agentName));
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetAiSessionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetAiSessionSelectorImpl::new,
                GitLabWorkItemWidgetAiSessionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        GitLabDuoWorkflowStatus.CREATED,
                        true,
                        new Connection<>(List.of("x"), false, null),
                        GitLabWorkItemWidgetType.AGENT_PLAN);
    }
}
