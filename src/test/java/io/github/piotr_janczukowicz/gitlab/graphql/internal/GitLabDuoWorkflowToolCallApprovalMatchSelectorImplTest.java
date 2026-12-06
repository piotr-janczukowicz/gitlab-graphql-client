package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowToolCallApprovalMatchType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowToolCallApprovalMatchSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"matchType\":\"EXACT_HASH\"" + "," + "\"matched\":true" + "," + "\"matchedPattern\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDuoWorkflowToolCallApprovalMatchSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.matchType());
        values.add(selector.matched());
        values.add(selector.matchedPattern());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowToolCallApprovalMatchSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowToolCallApprovalMatchSelectorImpl::new,
                GitLabDuoWorkflowToolCallApprovalMatchSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabDuoWorkflowToolCallApprovalMatchType.EXACT_HASH, true, "x");
    }
}
