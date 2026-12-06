package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDeleteDuoWorkflowsWorkflowPayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + "," + "\"success\":true" + "}";

    private static List<Object> readWithArguments(final GitLabDeleteDuoWorkflowsWorkflowPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.success());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDeleteDuoWorkflowsWorkflowPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDeleteDuoWorkflowsWorkflowPayloadSelectorImpl::new,
                GitLabDeleteDuoWorkflowsWorkflowPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), true);
    }
}
