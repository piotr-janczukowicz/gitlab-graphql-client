package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionDistributionSliceSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiGovernanceSessionDistributionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"slices\":[{\"developers\": 1}]" + "," + "\"totalDevelopers\":1"
            + "," + "\"totalSessions\":1" + "}";

    private static List<Object> readWithArguments(final GitLabAiGovernanceSessionDistributionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.slices(GitLabAiGovernanceSessionDistributionSliceSelector::developers));
        values.add(selector.totalDevelopers());
        values.add(selector.totalSessions());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiGovernanceSessionDistributionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiGovernanceSessionDistributionSelectorImpl::new,
                GitLabAiGovernanceSessionDistributionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(1), 1, 1);
    }
}
