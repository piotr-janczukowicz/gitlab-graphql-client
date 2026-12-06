package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemsHierarchyReorderPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"adjacentWorkItem\":{\"archived\": true}" + ","
            + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"parentWorkItem\":{\"archived\": true}" + "," + "\"workItem\":{\"archived\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemsHierarchyReorderPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adjacentWorkItem(GitLabWorkItemSelector::archived));
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.parentWorkItem(GitLabWorkItemSelector::archived));
        values.add(selector.workItem(GitLabWorkItemSelector::archived));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemsHierarchyReorderPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemsHierarchyReorderPayloadSelectorImpl::new,
                GitLabWorkItemsHierarchyReorderPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", List.of("x"), true, true);
    }
}
