package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemRemoveLinkedItemsPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"message\":\"x\"" + "," + "\"workItem\":{\"archived\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemRemoveLinkedItemsPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.message());
        values.add(selector.workItem(GitLabWorkItemSelector::archived));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemRemoveLinkedItemsPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemRemoveLinkedItemsPayloadSelectorImpl::new,
                GitLabWorkItemRemoveLinkedItemsPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), "x", true);
    }
}
