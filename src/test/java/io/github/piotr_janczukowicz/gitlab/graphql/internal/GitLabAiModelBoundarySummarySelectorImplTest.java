package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryRuleCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiModelBoundarySummarySelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"allowed\":1" + "," + "\"blockedByRule\":[{\"count\": 1}]" + "," + "\"total\":1" + "}";

    private static List<Object> readWithArguments(final GitLabAiModelBoundarySummarySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowed());
        values.add(selector.blockedByRule(GitLabAiModelBoundaryRuleCountSelector::count));
        values.add(selector.total());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiModelBoundarySummarySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiModelBoundarySummarySelectorImpl::new,
                GitLabAiModelBoundarySummarySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, List.of(1), 1);
    }
}
