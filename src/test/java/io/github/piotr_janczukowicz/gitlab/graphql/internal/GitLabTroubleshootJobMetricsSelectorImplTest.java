package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTroubleshootJobMetricsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"troubleshootJobEventCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabTroubleshootJobMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.troubleshootJobEventCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTroubleshootJobMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTroubleshootJobMetricsSelectorImpl::new,
                GitLabTroubleshootJobMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1);
    }
}
