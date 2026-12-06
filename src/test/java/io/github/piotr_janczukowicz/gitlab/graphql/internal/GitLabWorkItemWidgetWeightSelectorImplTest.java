package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionWeightSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabWorkItemWidgetWeightSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"rolledUpCompletedWeight\":1" + "," + "\"rolledUpWeight\":1" + "," + "\"type\":\"AGENT_PLAN\"" + ","
                    + "\"weight\":1" + "," + "\"widgetDefinition\":{\"type\": \"AGENT_PLAN\"}" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetWeightSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.rolledUpCompletedWeight());
        values.add(selector.rolledUpWeight());
        values.add(selector.type());
        values.add(selector.weight());
        values.add(selector.widgetDefinition(GitLabWorkItemWidgetDefinitionWeightSelector::type));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetWeightSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetWeightSelectorImpl::new,
                GitLabWorkItemWidgetWeightSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(1, 1, GitLabWorkItemWidgetType.AGENT_PLAN, 1, GitLabWorkItemWidgetType.AGENT_PLAN);
    }
}
