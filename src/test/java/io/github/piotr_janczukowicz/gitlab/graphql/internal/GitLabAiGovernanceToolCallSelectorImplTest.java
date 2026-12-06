package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolActionType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiGovernanceToolCallSelectorImplTest {

    private static final String RESPONSE = "{" + "\"actionType\":\"READ\"" + "," + "\"count\":1" + ","
            + "\"title\":\"x\"" + "," + "\"toolName\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiGovernanceToolCallSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actionType());
        values.add(selector.count());
        values.add(selector.title());
        values.add(selector.toolName());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiGovernanceToolCallSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiGovernanceToolCallSelectorImpl::new,
                GitLabAiGovernanceToolCallSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabAiToolActionType.READ, 1, "x", "x");
    }
}
