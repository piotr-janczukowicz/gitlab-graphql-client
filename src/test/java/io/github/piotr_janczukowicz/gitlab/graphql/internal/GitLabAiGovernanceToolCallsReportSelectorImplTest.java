package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceToolCallSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceToolCallsByRiskSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiToolActionType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiGovernanceToolCallsReportSelectorImplTest {

    private static final String RESPONSE = "{" + "\"approximate\":true" + "," + "\"byRisk\":{\"approximate\": true}"
            + "," + "\"nodes\":[{\"actionType\": \"READ\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabAiGovernanceToolCallsReportSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.approximate());
        values.add(selector.byRisk(GitLabAiGovernanceToolCallsByRiskSelector::approximate));
        values.add(selector.nodes(GitLabAiGovernanceToolCallSelector::actionType));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiGovernanceToolCallsReportSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiGovernanceToolCallsReportSelectorImpl::new,
                GitLabAiGovernanceToolCallsReportSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, List.of(GitLabAiToolActionType.READ));
    }
}
