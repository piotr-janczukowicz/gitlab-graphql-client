package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStateCountsTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeDepthLimitReachedByTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetHierarchyChildrenFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetHierarchySelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"ancestors\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"children\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"depthLimitReachedByType\":[{\"depthLimitReached\": true}]" + "," + "\"hasChildren\":true" + ","
            + "\"hasParent\":true" + "," + "\"parent\":{\"archived\": true}" + ","
            + "\"rolledUpCountsByType\":[{\"countsByState\": {\"all\": 1}}]" + "," + "\"type\":\"AGENT_PLAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetHierarchySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.ancestors(Paging.first(1), GitLabWorkItemSelector::archived));
        values.add(selector.children(
                Paging.first(1),
                GitLabWorkItemWidgetHierarchyChildrenFilterBuilder.builder()
                        .state(GitLabWorkItemState.OPEN)
                        .build(),
                GitLabWorkItemSelector::archived));
        values.add(
                selector.depthLimitReachedByType(GitLabWorkItemTypeDepthLimitReachedByTypeSelector::depthLimitReached));
        values.add(selector.hasChildren());
        values.add(selector.hasParent());
        values.add(selector.parent(GitLabWorkItemSelector::archived));
        values.add(selector.rolledUpCountsByType(
                child -> child.countsByState(GitLabWorkItemStateCountsTypeSelector::all)));
        values.add(selector.type());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabWorkItemWidgetHierarchySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.children(Paging.first(1), GitLabWorkItemSelector::archived));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetHierarchySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetHierarchySelectorImpl::new,
                GitLabWorkItemWidgetHierarchySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        List.of(true),
                        true,
                        true,
                        true,
                        List.of(1),
                        GitLabWorkItemWidgetType.AGENT_PLAN);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetHierarchySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetHierarchySelectorImpl::new,
                GitLabWorkItemWidgetHierarchySelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(true), false, null));
    }
}
