package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMcpMetricsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"finishMcpToolCallEventCount\":1" + "," + "\"startMcpToolCallEventCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabMcpMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.finishMcpToolCallEventCount());
        values.add(selector.startMcpToolCallEventCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMcpMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabMcpMetricsSelectorImpl::new, GitLabMcpMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1);
    }
}
