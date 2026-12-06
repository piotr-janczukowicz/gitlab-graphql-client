package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabWorkItemWidgetLabelsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"allowsScopedLabels\":true" + ","
            + "\"labels\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetLabelsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowsScopedLabels());
        values.add(selector.labels(Paging.first(1), GitLabLabelSelector::archived));
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetLabelsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetLabelsSelectorImpl::new,
                GitLabWorkItemWidgetLabelsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true, new Connection<>(List.of(true), false, null), GitLabWorkItemWidgetType.AGENT_PLAN);
    }
}
