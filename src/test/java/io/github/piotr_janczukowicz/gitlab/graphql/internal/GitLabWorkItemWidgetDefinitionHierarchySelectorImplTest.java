package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetDefinitionHierarchySelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"allowedChildTypes\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"allowedParentTypes\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"autoExpandTreeOnMove\":true" + "," + "\"propagatesMilestone\":true" + ","
            + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetDefinitionHierarchySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowedChildTypes(Paging.first(1), GitLabWorkItemTypeSelector::archived));
        values.add(selector.allowedParentTypes(Paging.first(1), GitLabWorkItemTypeSelector::archived));
        values.add(selector.autoExpandTreeOnMove());
        values.add(selector.propagatesMilestone());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetDefinitionHierarchySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetDefinitionHierarchySelectorImpl::new,
                GitLabWorkItemWidgetDefinitionHierarchySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        true,
                        true,
                        GitLabWorkItemWidgetType.AGENT_PLAN);
    }
}
