package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetDefinitionStartAndDueDateSelectorImplTest {

    private static final String RESPONSE = "{" + "\"canRollUp\":true" + "," + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabWorkItemWidgetDefinitionStartAndDueDateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.canRollUp());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetDefinitionStartAndDueDateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetDefinitionStartAndDueDateSelectorImpl::new,
                GitLabWorkItemWidgetDefinitionStartAndDueDateSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, GitLabWorkItemWidgetType.AGENT_PLAN);
    }
}
