package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAgentPlatformFlowMetricSelectorImplTest {

    private static final String RESPONSE = "{" + "\"completionRate\":1.5" + "," + "\"flowType\":\"x\"" + ","
            + "\"medianExecutionTime\":1.5" + "," + "\"sessionsCount\":1" + "," + "\"usersCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabAgentPlatformFlowMetricSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.completionRate());
        values.add(selector.flowType());
        values.add(selector.medianExecutionTime());
        values.add(selector.sessionsCount());
        values.add(selector.usersCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAgentPlatformFlowMetricSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAgentPlatformFlowMetricSelectorImpl::new,
                GitLabAgentPlatformFlowMetricSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, "x", 1.5, 1, 1);
    }
}
