package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoMessageSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowBranchSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"forkThreadTs\":\"x\"" + "," + "\"messages\":[{\"alternativeCount\": 1}]" + "}";

    private static List<Object> readWithArguments(final GitLabDuoWorkflowBranchSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.forkThreadTs());
        values.add(selector.messages(GitLabDuoMessageSelector::alternativeCount));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowBranchSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowBranchSelectorImpl::new,
                GitLabDuoWorkflowBranchSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of(1));
    }
}
