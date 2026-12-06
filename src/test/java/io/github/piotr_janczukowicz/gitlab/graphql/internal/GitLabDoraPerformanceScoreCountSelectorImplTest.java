package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDoraPerformanceScoreCountSelectorImplTest {

    private static final String RESPONSE = "{" + "\"highProjectsCount\":1" + "," + "\"lowProjectsCount\":1" + ","
            + "\"mediumProjectsCount\":1" + "," + "\"metricName\":\"x\"" + "," + "\"noDataProjectsCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabDoraPerformanceScoreCountSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.highProjectsCount());
        values.add(selector.lowProjectsCount());
        values.add(selector.mediumProjectsCount());
        values.add(selector.metricName());
        values.add(selector.noDataProjectsCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDoraPerformanceScoreCountSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDoraPerformanceScoreCountSelectorImpl::new,
                GitLabDoraPerformanceScoreCountSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1, "x", 1);
    }
}
