package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolActionType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolRuleSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBulkToolRuleResultSelectorImplTest {

    private static final String RESPONSE = "{" + "\"errors\":[\"x\"]" + "," + "\"toolId\":\"x\"" + ","
            + "\"toolRule\":{\"actionType\": \"READ\"}" + "}";

    private static List<Object> readWithArguments(final GitLabBulkToolRuleResultSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.errors());
        values.add(selector.toolId());
        values.add(selector.toolRule(GitLabAiToolRuleSelector::actionType));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabBulkToolRuleResultSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabBulkToolRuleResultSelectorImpl::new,
                GitLabBulkToolRuleResultSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), "x", GitLabAiToolActionType.READ);
    }
}
