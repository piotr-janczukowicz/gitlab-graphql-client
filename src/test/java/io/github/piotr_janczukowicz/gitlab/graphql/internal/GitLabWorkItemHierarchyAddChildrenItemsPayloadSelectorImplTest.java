package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemHierarchyAddChildrenItemsPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"addedChildren\":[{\"archived\": true}]" + ","
            + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(
            final GitLabWorkItemHierarchyAddChildrenItemsPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.addedChildren(GitLabWorkItemSelector::archived));
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemHierarchyAddChildrenItemsPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemHierarchyAddChildrenItemsPayloadSelectorImpl::new,
                GitLabWorkItemHierarchyAddChildrenItemsPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(true), "x", List.of("x"));
    }
}
