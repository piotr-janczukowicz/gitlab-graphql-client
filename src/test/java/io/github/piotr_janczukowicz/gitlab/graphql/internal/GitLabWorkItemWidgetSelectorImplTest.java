package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetAgentPlanSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetSelectorImplTest {

    private static final String RESPONSE = "{" + "\"type\":\"AGENT_PLAN\"" + "," + "\"aiPlanningEnabled\":true" + ","
            + "\"__typename\":\"WorkItemWidgetAgentPlan\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.type());
        values.add(selector.on(
                GitLabWorkItemWidgetAgentPlanSelector.class, GitLabWorkItemWidgetAgentPlanSelector::aiPlanningEnabled));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetSelectorImpl::new,
                GitLabWorkItemWidgetSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabWorkItemWidgetType.AGENT_PLAN, true);
    }
}
