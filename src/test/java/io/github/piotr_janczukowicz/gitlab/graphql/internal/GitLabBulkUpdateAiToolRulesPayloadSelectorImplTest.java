package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBulkToolRuleResultSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBulkUpdateAiToolRulesPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"results\":[{\"errors\": [\"x\"]}]" + "}";

    private static List<Object> readWithArguments(final GitLabBulkUpdateAiToolRulesPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.results(GitLabBulkToolRuleResultSelector::errors));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabBulkUpdateAiToolRulesPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabBulkUpdateAiToolRulesPayloadSelectorImpl::new,
                GitLabBulkUpdateAiToolRulesPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), List.of(List.of("x")));
    }
}
