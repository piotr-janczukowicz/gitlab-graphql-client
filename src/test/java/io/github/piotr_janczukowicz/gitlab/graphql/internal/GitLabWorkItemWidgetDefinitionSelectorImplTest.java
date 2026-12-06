package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionAssigneesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetDefinitionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"type\":\"AGENT_PLAN\"" + "," + "\"allowsMultipleAssignees\":true"
            + "," + "\"__typename\":\"WorkItemWidgetDefinitionAssignees\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetDefinitionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.type());
        values.add(selector.on(
                GitLabWorkItemWidgetDefinitionAssigneesSelector.class,
                GitLabWorkItemWidgetDefinitionAssigneesSelector::allowsMultipleAssignees));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetDefinitionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetDefinitionSelectorImpl::new,
                GitLabWorkItemWidgetDefinitionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabWorkItemWidgetType.AGENT_PLAN, true);
    }
}
