package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceToolRisk;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiGovernanceToolCallsRiskSliceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"count\":1" + "," + "\"risk\":\"READ\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiGovernanceToolCallsRiskSliceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count());
        values.add(selector.risk());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiGovernanceToolCallsRiskSliceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiGovernanceToolCallsRiskSliceSelectorImpl::new,
                GitLabAiGovernanceToolCallsRiskSliceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, GitLabAiGovernanceToolRisk.READ);
    }
}
